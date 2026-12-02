package br.tec.ebz.polygon.connector.jumpserver.helpers;

import br.tec.ebz.polygon.connector.jumpserver.api.entities.JumpServerUserGroup;
import br.tec.ebz.polygon.connector.jumpserver.schemas.UserGroupSchema;
import org.identityconnectors.framework.common.objects.*;
import tools.jackson.databind.json.JsonMapper;

public abstract class JumpServerUserGroupTranslator extends ObjectTranslator {
    public static ConnectorObject translate(
            JumpServerUserGroup userGroup, ObjectClass objectClass, JsonMapper jsonMapper) {
        ConnectorObjectBuilder builder = new ConnectorObjectBuilder();
        builder.setObjectClass(objectClass);

        addAttribute(builder, Uid.NAME, userGroup.getId());
        addAttribute(builder, Name.NAME, userGroup.getName());
        addAttribute(builder, UserGroupSchema.USERS, toJsonList(userGroup.getUsers(), jsonMapper));
        addAttribute(builder, UserGroupSchema.USERS_AMOUNT, userGroup.getUsersAmount());
        addAttribute(builder, UserGroupSchema.LABELS, toJsonList(userGroup.getLabels(), jsonMapper));
        addAttribute(builder, UserGroupSchema.ORG_ID, userGroup.getOrgId());
        addAttribute(builder, UserGroupSchema.ORG_NAME, userGroup.getOrgName());
        addAttribute(builder, UserGroupSchema.DATE_CREATED, userGroup.getDateCreated());
        addAttribute(builder, UserGroupSchema.COMMENT, userGroup.getComment());
        addAttribute(builder, UserGroupSchema.CREATED_BY, userGroup.getCreatedBy());

        return builder.build();
    }
}
