package br.tec.ebz.polygon.connector.jumpserver.schemas;

public interface OrgSchema {
    String ID = "id";
    String NAME = "name";
    String RESOURCE_STATISTICS = "resource_statistics";
    String USERS_AMOUNT = RESOURCE_STATISTICS + ".users_amount";
    String GROUPS_AMOUNT = RESOURCE_STATISTICS + ".groups_amount";
    String ASSETS_AMOUNT = RESOURCE_STATISTICS + ".assets_amount";
    String NODES_AMOUNT = RESOURCE_STATISTICS + ".nodes_amount";
    String ZONES_AMOUNT = RESOURCE_STATISTICS + ".zones_amount";
    String GATEWAYS_AMOUNT = RESOURCE_STATISTICS + ".gateways_amount";
    String ASSET_PERMS_AMOUNT = RESOURCE_STATISTICS + ".asset_perms_amount";
    String IS_DEFAULT = "is_default";
    String IS_ROOT = "is_root";
    String INTERNAL = "internal";
    String DATE_CREATED = "date_created";
    String CREATED_BY = "created_by";
    String COMMENT = "comment";
}
