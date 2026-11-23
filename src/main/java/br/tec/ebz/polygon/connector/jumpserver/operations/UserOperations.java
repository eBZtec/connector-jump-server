package br.tec.ebz.polygon.connector.jumpserver.operations;

import br.tec.ebz.polygon.connector.jumpserver.JumpServerConfiguration;
import br.tec.ebz.polygon.connector.jumpserver.api.entities.JumpServerUser;
import br.tec.ebz.polygon.connector.jumpserver.api.entities.PaginatedResponse;
import br.tec.ebz.polygon.connector.jumpserver.api.entities.UserSearchParams;
import br.tec.ebz.polygon.connector.jumpserver.api.services.UsersService;
import br.tec.ebz.polygon.connector.jumpserver.helpers.JumpServerFilterTranslator;
import org.identityconnectors.common.logging.Log;
import org.identityconnectors.framework.common.objects.*;
import org.identityconnectors.framework.common.objects.filter.Filter;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class UserOperations extends ObjectOperations implements Operations {
    private static final Log LOG = Log.getLog(UserOperations.class);

    public static final String OBJECT_CLASS_NAME = "user";
    public static final ObjectClass OBJECT_CLASS = new ObjectClass(OBJECT_CLASS_NAME);

    private final UsersService usersService;
    private final JumpServerConfiguration configuration;

    public UserOperations(UsersService usersService, JumpServerConfiguration configuration) {
        this.usersService = usersService;
        this.configuration = configuration;
    }

    @Override
    public Uid create(Set<Attribute> attributes) {
        return null;
    }

    @Override
    public Set<AttributeDelta> update(Uid uid, Set<AttributeDelta> attributeDeltas) {
        return Set.of();
    }

    @Override
    public void delete(Uid uid) {

    }

    @Override
    public void search(Filter filter, ResultsHandler resultsHandler) {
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
    }

    @Override
    public ObjectClassInfo schema() {
        return null;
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
