package br.tec.ebz.polygon.connector.jumpserver.helpers;

import br.tec.ebz.polygon.connector.jumpserver.api.entities.JumpServerOrg;
import br.tec.ebz.polygon.connector.jumpserver.schemas.OrgSchema;
import org.identityconnectors.framework.common.objects.*;

public abstract class JumpServerOrgTranslator extends ObjectTranslator {
    public static ConnectorObject translate(JumpServerOrg org, ObjectClass objectClass) {
        ConnectorObjectBuilder builder = new ConnectorObjectBuilder();
        builder.setObjectClass(objectClass);

        addAttribute(builder, Uid.NAME, org.getId());
        addAttribute(builder, Name.NAME, org.getName());
        addAttribute(builder, OrgSchema.USERS_AMOUNT, org.getResourceStatistics().getUsersAmount());
        addAttribute(builder, OrgSchema.GROUPS_AMOUNT, org.getResourceStatistics().getGroupsAmount());
        addAttribute(builder, OrgSchema.ASSETS_AMOUNT, org.getResourceStatistics().getAssetsAmount());
        addAttribute(builder, OrgSchema.NODES_AMOUNT, org.getResourceStatistics().getNodesAmount());
        addAttribute(builder, OrgSchema.ZONES_AMOUNT, org.getResourceStatistics().getZonesAmount());
        addAttribute(builder, OrgSchema.GATEWAYS_AMOUNT, org.getResourceStatistics().getGatewaysAmount());
        addAttribute(builder, OrgSchema.ASSET_PERMS_AMOUNT, org.getResourceStatistics().getAssetPermsAmount());
        addAttribute(builder, OrgSchema.IS_DEFAULT, org.getDefault());
        addAttribute(builder, OrgSchema.IS_ROOT, org.getRoot());
        addAttribute(builder, OrgSchema.INTERNAL, org.getInternal());
        addAttribute(builder, OrgSchema.DATE_CREATED, org.getDateCreated());
        addAttribute(builder, OrgSchema.CREATED_BY, org.getCreatedBy());
        addAttribute(builder, OrgSchema.COMMENT, org.getComment());

        return builder.build();
    }
}
