package br.tec.ebz.polygon.connector.jumpserver.schemas;

import org.identityconnectors.framework.common.objects.*;

public class UserGroupObjectClass extends GenericObjectClassInfo {
    private final String objectClassName;

    public UserGroupObjectClass(String objectClassName) {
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
                        UserGroupSchema.ID,
                        AttributeInfo.Flags.NOT_UPDATEABLE,
                        AttributeInfo.Flags.NOT_CREATABLE
                )
        );

        objectClassInfoBuilder.addAttributeInfo(
                buildAttributeInfo(
                        Name.NAME,
                        String.class,
                        UserGroupSchema.NAME,
                        AttributeInfo.Flags.REQUIRED
                )
        );

        objectClassInfoBuilder.addAttributeInfo(
                buildAttributeInfo(
                        UserGroupSchema.USERS,
                        String.class,
                        AttributeInfo.Subtypes.STRING_JSON,
                        null,
                        AttributeInfo.Flags.MULTIVALUED
                )
        );

        objectClassInfoBuilder.addAttributeInfo(
                buildAttributeInfo(
                        UserGroupSchema.LABELS,
                        String.class,
                        AttributeInfo.Subtypes.STRING_JSON,
                        null,
                        AttributeInfo.Flags.MULTIVALUED
                )
        );

        objectClassInfoBuilder.addAttributeInfo(
                buildAttributeInfo(
                        UserGroupSchema.ORG_ID,
                        String.class,
                        AttributeInfo.Subtypes.STRING_UUID,
                        null
                )
        );

        objectClassInfoBuilder.addAttributeInfo(
                buildAttributeInfo(
                        UserGroupSchema.ORG_NAME,
                        String.class,
                        null,
                        AttributeInfo.Flags.NOT_UPDATEABLE,
                        AttributeInfo.Flags.NOT_CREATABLE
                )
        );

        objectClassInfoBuilder.addAttributeInfo(
                buildAttributeInfo(
                        UserGroupSchema.DATE_CREATED,
                        String.class,
                        null,
                        AttributeInfo.Flags.NOT_UPDATEABLE,
                        AttributeInfo.Flags.NOT_CREATABLE
                )
        );

        objectClassInfoBuilder.addAttributeInfo(
                buildAttributeInfo(
                        UserGroupSchema.CREATED_BY,
                        String.class,
                        null,
                        AttributeInfo.Flags.NOT_UPDATEABLE,
                        AttributeInfo.Flags.NOT_CREATABLE
                )
        );

        objectClassInfoBuilder.addAttributeInfo(
                buildAttributeInfo(
                        UserGroupSchema.COMMENT,
                        String.class,
                        null
                )
        );

        objectClassInfoBuilder.addAttributeInfo(
                buildAttributeInfo(
                        UserGroupSchema.USERS_AMOUNT,
                        Integer.class,
                        null,
                        AttributeInfo.Flags.NOT_UPDATEABLE,
                        AttributeInfo.Flags.NOT_CREATABLE
                )
        );

        return objectClassInfoBuilder.build();
    }
}
