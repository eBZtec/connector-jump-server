package br.tec.ebz.polygon.connector.jumpserver.operations;

import br.tec.ebz.polygon.connector.jumpserver.JumpServerConfiguration;
import br.tec.ebz.polygon.connector.jumpserver.api.entities.*;
import br.tec.ebz.polygon.connector.jumpserver.api.services.GroupsService;
import br.tec.ebz.polygon.connector.jumpserver.helpers.JumpServerFilterTranslator;
import br.tec.ebz.polygon.connector.jumpserver.helpers.JumpServerUserGroupTranslator;
import br.tec.ebz.polygon.connector.jumpserver.schemas.UserGroupObjectClass;
import org.identityconnectors.common.logging.Log;
import org.identityconnectors.framework.common.objects.*;
import org.identityconnectors.framework.common.objects.filter.Filter;
import tools.jackson.databind.json.JsonMapper;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class UserGroupOperations extends ObjectOperations implements Operations<JumpServerUserGroup> {
    private static final Log LOG = Log.getLog(UserGroupOperations.class);

    public static final String OBJECT_CLASS_NAME = "UserGroup";
    public static final ObjectClass OBJECT_CLASS = new ObjectClass(OBJECT_CLASS_NAME);

    private final GroupsService groupsService;
    private final JumpServerConfiguration configuration;
    private final JsonMapper jsonMapper;

    public UserGroupOperations(
            GroupsService groupsService,
            JumpServerConfiguration configuration,
            JsonMapper jsonMapper
    ) {
        this.groupsService = groupsService;
        this.configuration = configuration;
        this.jsonMapper = jsonMapper;
    }

    @Override
    public Uid create(Set<Attribute> attributes) {
        JumpServerUserGroup userGroup = translate(attributes);
        JumpServerUserGroup userGroupCreated = groupsService.create(userGroup);

        LOG.ok("User Group \"{0}\" - \"{1}\" created", userGroupCreated.getId(), userGroupCreated.getName());

        return new Uid(userGroupCreated.getId());
    }

    @Override
    public Set<AttributeDelta> update(Uid uid, Set<AttributeDelta> attributeDeltas) {
        JumpServerUserGroup currentUserGroup = getByUid(uid);
        ConnectorObject currentUserGroupObject = JumpServerUserGroupTranslator.translate(
                currentUserGroup, OBJECT_CLASS, jsonMapper);
        Set<Attribute> userGroupUpdatedAttributes = updateObjectAttributes(uid, attributeDeltas, currentUserGroupObject);
        JumpServerUserGroup userGroupUpdated = JumpServerUserGroupTranslator.translate(userGroupUpdatedAttributes, jsonMapper);

        JumpServerUserGroup updatedUserGroup = groupsService.update(userGroupUpdated);

        LOG.ok("User Group \"{0}\" updated", updatedUserGroup.getId());
        return Set.of();
    }

    @Override
    public void delete(Uid uid) {
        groupsService.delete(uid.getUidValue());
        LOG.ok("Group \"{0}\" deleted", uid.getUidValue());
    }

    @Override
    public void search(Filter filter, ResultsHandler resultsHandler) {
        if (!JumpServerFilterTranslator.isFilterAttributeNameEqualTo(filter, Uid.NAME)) {
            List<JumpServerUserGroup> groups = list(filter);

            for (JumpServerUserGroup group : groups) {
                ConnectorObject connectorObject = translate(group);
                if (resultsHandler.handle(connectorObject)) {
                    LOG.ok("User group \"{0}\" processed", group.getName());
                }
            }
        } else {
            String id = JumpServerFilterTranslator.toQuery(filter);
            JumpServerUserGroup group = groupsService.get(id);

            if (group != null) {
                ConnectorObject connectorObject = translate(group);
                if (resultsHandler.handle(connectorObject)) {
                    LOG.ok("User group \"{0}\" processed", group.getName());
                }
            }
        }
    }

    @Override
    public ObjectClassInfo schema() {
        return new UserGroupObjectClass(OBJECT_CLASS_NAME).schema();
    }

    @Override
    public ConnectorObject translate(JumpServerUserGroup object) {
        return JumpServerUserGroupTranslator.translate(object, OBJECT_CLASS, jsonMapper);
    }

    @Override
    public JumpServerUserGroup translate(Set<Attribute> attributes) {
        return JumpServerUserGroupTranslator.translate(attributes, jsonMapper);
    }

    @Override
    public JumpServerUserGroup getByUid(Uid uid) {
        return groupsService.get(uid.getUidValue());
    }

    private List<JumpServerUserGroup> list(Filter filter) {
        int offset = 0;
        List<JumpServerUserGroup> groups = new ArrayList<>();
        PaginatedResponse<JumpServerUserGroup> groupsResult;

        final NameSearchParams nameSearchParams = new NameSearchParams();
        nameSearchParams.setLimit(configuration.getLimit());
        defineSearchQuery(filter, nameSearchParams);

        do {
            nameSearchParams.setOffset(offset);

            groupsResult = groupsService.search(nameSearchParams);
            groups.addAll(groupsResult.getResults());

            offset = offset + configuration.getLimit();

        } while (groupsResult.getNext() != null);

        LOG.ok("Found \"{0}\" user groups", groups.size());
        return groups;
    }

    private void defineSearchQuery(Filter filter, NameSearchParams params) {
        String q = JumpServerFilterTranslator.toQuery(filter);

        if (JumpServerFilterTranslator.isFilterAttributeNameEqualTo(filter, Name.NAME)) {
            params.setName(q);
        } else {
            params.setQ(q);
        }
    }
}
