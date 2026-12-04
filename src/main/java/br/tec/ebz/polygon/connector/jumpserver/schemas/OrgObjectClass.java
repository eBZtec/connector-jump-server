package br.tec.ebz.polygon.connector.jumpserver.schemas;

import org.identityconnectors.framework.common.objects.*;

public class OrgObjectClass extends GenericObjectClassInfo {
    private final String objectClassName;

    public OrgObjectClass(String objectClassName) {
        this.objectClassName = objectClassName;
    }

    public ObjectClassInfo schema() {
        ObjectClassInfoBuilder objectClassInfoBuilder = new ObjectClassInfoBuilder();
        objectClassInfoBuilder.setType(objectClassName);

        objectClassInfoBuilder.addAttributeInfo(
                buildAttributeInfo(
                        Uid.NAME,
                        String.class,
                        AttributeInfo.Subtypes.STRING_UUID,
                        OrgSchema.ID,
                        AttributeInfo.Flags.NOT_UPDATEABLE,
                        AttributeInfo.Flags.NOT_CREATABLE
                )
        );

        objectClassInfoBuilder.addAttributeInfo(
                buildAttributeInfo(
                        Name.NAME,
                        String.class,
                        OrgSchema.NAME,
                        AttributeInfo.Flags.NOT_UPDATEABLE,
                        AttributeInfo.Flags.NOT_CREATABLE
                )
        );

        objectClassInfoBuilder.addAttributeInfo(
                buildAttributeInfo(
                        OrgSchema.USERS_AMOUNT,
                        Integer.class,
                        null,
                        AttributeInfo.Flags.NOT_UPDATEABLE,
                        AttributeInfo.Flags.NOT_CREATABLE
                )
        );

        objectClassInfoBuilder.addAttributeInfo(
                buildAttributeInfo(
                        OrgSchema.GROUPS_AMOUNT,
                        Integer.class,
                        null,
                        AttributeInfo.Flags.NOT_UPDATEABLE,
                        AttributeInfo.Flags.NOT_CREATABLE
                )
        );

        objectClassInfoBuilder.addAttributeInfo(
                buildAttributeInfo(
                        OrgSchema.ASSETS_AMOUNT,
                        Integer.class,
                        null,
                        AttributeInfo.Flags.NOT_UPDATEABLE,
                        AttributeInfo.Flags.NOT_CREATABLE
                )
        );

        objectClassInfoBuilder.addAttributeInfo(
                buildAttributeInfo(
                        OrgSchema.NODES_AMOUNT,
                        Integer.class,
                        null,
                        AttributeInfo.Flags.NOT_UPDATEABLE,
                        AttributeInfo.Flags.NOT_CREATABLE
                )
        );

        objectClassInfoBuilder.addAttributeInfo(
                buildAttributeInfo(
                        OrgSchema.ZONES_AMOUNT,
                        Integer.class,
                        null,
                        AttributeInfo.Flags.NOT_UPDATEABLE,
                        AttributeInfo.Flags.NOT_CREATABLE
                )
        );

        objectClassInfoBuilder.addAttributeInfo(
                buildAttributeInfo(
                        OrgSchema.GATEWAYS_AMOUNT,
                        Integer.class,
                        null,
                        AttributeInfo.Flags.NOT_UPDATEABLE,
                        AttributeInfo.Flags.NOT_CREATABLE
                )
        );

        objectClassInfoBuilder.addAttributeInfo(
                buildAttributeInfo(
                        OrgSchema.ASSET_PERMS_AMOUNT,
                        Integer.class,
                        null,
                        AttributeInfo.Flags.NOT_UPDATEABLE,
                        AttributeInfo.Flags.NOT_CREATABLE
                )
        );

        objectClassInfoBuilder.addAttributeInfo(
                buildAttributeInfo(
                        OrgSchema.IS_DEFAULT,
                        Boolean.class,
                        null,
                        AttributeInfo.Flags.NOT_UPDATEABLE,
                        AttributeInfo.Flags.NOT_CREATABLE
                )
        );

        objectClassInfoBuilder.addAttributeInfo(
                buildAttributeInfo(
                        OrgSchema.IS_ROOT,
                        Boolean.class,
                        null,
                        AttributeInfo.Flags.NOT_UPDATEABLE,
                        AttributeInfo.Flags.NOT_CREATABLE
                )
        );

        objectClassInfoBuilder.addAttributeInfo(
                buildAttributeInfo(
                        OrgSchema.INTERNAL,
                        Boolean.class,
                        null,
                        AttributeInfo.Flags.NOT_UPDATEABLE,
                        AttributeInfo.Flags.NOT_CREATABLE
                )
        );

        objectClassInfoBuilder.addAttributeInfo(
                buildAttributeInfo(
                        OrgSchema.DATE_CREATED,
                        String.class,
                        null,
                        AttributeInfo.Flags.NOT_UPDATEABLE,
                        AttributeInfo.Flags.NOT_CREATABLE
                )
        );

        objectClassInfoBuilder.addAttributeInfo(
                buildAttributeInfo(
                        OrgSchema.CREATED_BY,
                        String.class,
                        null,
                        AttributeInfo.Flags.NOT_UPDATEABLE,
                        AttributeInfo.Flags.NOT_CREATABLE
                )
        );

        objectClassInfoBuilder.addAttributeInfo(
                buildAttributeInfo(
                        OrgSchema.COMMENT,
                        String.class,
                        null,
                        AttributeInfo.Flags.NOT_UPDATEABLE,
                        AttributeInfo.Flags.NOT_CREATABLE
                )
        );

        return objectClassInfoBuilder.build();
    }
}
