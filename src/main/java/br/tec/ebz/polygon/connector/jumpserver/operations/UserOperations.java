package br.tec.ebz.polygon.connector.jumpserver.operations;

import br.tec.ebz.polygon.connector.jumpserver.JumpServerConfiguration;
import br.tec.ebz.polygon.connector.jumpserver.api.entities.*;
import br.tec.ebz.polygon.connector.jumpserver.api.services.UsersService;
import br.tec.ebz.polygon.connector.jumpserver.helpers.JumpServerFilterTranslator;
import br.tec.ebz.polygon.connector.jumpserver.helpers.JumpServerUserTranslator;
import br.tec.ebz.polygon.connector.jumpserver.schemas.UserObjectClass;
import br.tec.ebz.polygon.connector.jumpserver.schemas.UserSchema;
import com.evolveum.polygon.common.GuardedStringAccessor;
import org.identityconnectors.common.logging.Log;
import org.identityconnectors.common.security.GuardedString;
import org.identityconnectors.framework.common.objects.*;
import org.identityconnectors.framework.common.objects.filter.Filter;
import tools.jackson.databind.json.JsonMapper;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class UserOperations extends ObjectOperations implements Operations<JumpServerUser> {
    private static final Log LOG = Log.getLog(UserOperations.class);

    public static final String OBJECT_CLASS_NAME = "user";
    public static final ObjectClass OBJECT_CLASS = new ObjectClass(OBJECT_CLASS_NAME);

    private final UsersService usersService;
    private final JumpServerConfiguration configuration;
    private final JsonMapper jsonMapper;

    public UserOperations(UsersService usersService, JsonMapper jsonMapper, JumpServerConfiguration configuration) {
        this.usersService = usersService;
        this.configuration = configuration;
        this.jsonMapper = jsonMapper;
    }

    @Override
    public Uid create(Set<Attribute> attributes) {
        JumpServerUser user = translate(attributes);

        JumpServerUser result = usersService.create(user);
        LOG.ok("Created user \"{0}\" with id \"{1}\"", result.getUserName(), result.getId());

        resetPassword(result.getId(), attributes);

        return new Uid(result.getId());
    }

    private void resetPassword(String uid, Set<Attribute> attributes) {
        GuardedString password = getAttributeValue(OperationalAttributes.PASSWORD_NAME, GuardedString.class, attributes);

        if (password != null) {
            GuardedStringAccessor accessor = new GuardedStringAccessor();
            password.access(accessor);

            usersService.resetPassword(uid, new ResetPasswordRequest(accessor.getClearString()));
            LOG.ok("Password updated for user \"{0}\"", uid);
        }
    }

    @Override
    public Set<AttributeDelta> update(Uid uid, Set<AttributeDelta> attributeDeltas) {
        JumpServerUser currentUser = getByUid(uid);
        ConnectorObject currentUserObject = JumpServerUserTranslator.translate(currentUser, OBJECT_CLASS, jsonMapper);
        Set<Attribute> userUpdatedAttributes = updateObjectAttributes(uid, attributeDeltas, currentUserObject);
        JumpServerUser updatedUser = JumpServerUserTranslator.translate(userUpdatedAttributes, jsonMapper);

        JumpServerUser updatedUserResult = usersService.update(uid.getUidValue(), updatedUser);

        LOG.info("User {0} updated", updatedUserResult);
        return Set.of();
    }

    @Override
    public void delete(Uid uid) {
        String id = uid.getUidValue();
        usersService.delete(id);

        LOG.ok("User \"{0}\" deleted", id);
    }

    @Override
    public void search(Filter filter, ResultsHandler resultsHandler) {
        List<JumpServerUser> users = listUsers(filter);
        for (JumpServerUser user: users) {
            ConnectorObject connectorObject = translate(user);
            if (resultsHandler.handle(connectorObject)) {
                LOG.ok("User \"{0}\" processed", user.getUserName());
            }
        }
    }

    private List<JumpServerUser> listUsers(Filter filter) {
        int offset = 0;
        List<JumpServerUser> users = new ArrayList<>();
        PaginatedResponse<JumpServerUser> usersResult;

        final UserSearchParams userSearchParams = new UserSearchParams();
        userSearchParams.setLimit(configuration.getLimit());
        defineSearchQuery(filter, userSearchParams);

        do {
            userSearchParams.setOffset(offset);

            usersResult = usersService.search(userSearchParams);
            users.addAll(usersResult.getResults());

            offset = offset + configuration.getLimit();

        } while (usersResult.getNext() != null);

        LOG.ok("Found \"{0}\" users", users.size());
        return users;
    }

    @Override
    public ObjectClassInfo schema() {
        return new UserObjectClass(OBJECT_CLASS_NAME).schema();
    }

    @Override
    public ConnectorObject translate(JumpServerUser user) {
        return JumpServerUserTranslator.translate(user, OBJECT_CLASS, jsonMapper);
    }

    @Override
    public JumpServerUser translate(Set<Attribute> attributes) {
        return JumpServerUserTranslator.translate(attributes, jsonMapper);
    }

    @Override
    public JumpServerUser getByUid(Uid uid) {
        return usersService.getById(uid.getUidValue());
    }

    public void defineSearchQuery(Filter filter, UserSearchParams userSearchParams) {
        String q = JumpServerFilterTranslator.toQuery(filter);

        if (JumpServerFilterTranslator.isFilterAttributeNameEqualTo(filter, Uid.NAME)) {
            userSearchParams.setId(q);
        } else {
            userSearchParams.setQ(q);
        }
    }
}
