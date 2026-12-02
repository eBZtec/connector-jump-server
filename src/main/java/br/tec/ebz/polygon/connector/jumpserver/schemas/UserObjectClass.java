package br.tec.ebz.polygon.connector.jumpserver.schemas;

import org.identityconnectors.common.security.GuardedString;
import org.identityconnectors.framework.common.objects.*;

public class UserObjectClass extends GenericObjectClassInfo{
    private final String objectClassName;

    public UserObjectClass(String objectClassName) {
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
                        UserSchema.ID,
                        AttributeInfo.Flags.NOT_UPDATEABLE,
                        AttributeInfo.Flags.NOT_CREATABLE
                )
        );

        objectClassInfoBuilder.addAttributeInfo(
                buildAttributeInfo(
                        Name.NAME,
                        String.class,
                        UserSchema.USERNAME,
                        AttributeInfo.Flags.REQUIRED
                )
        );

        objectClassInfoBuilder.addAttributeInfo(
                buildAttributeInfo(
                        UserSchema.NAME,
                        String.class,
                        null,
                        AttributeInfo.Flags.REQUIRED
                )
        );

        objectClassInfoBuilder.addAttributeInfo(
                buildAttributeInfo(
                        UserSchema.EMAIL,
                        String.class,
                        null,
                        AttributeInfo.Flags.REQUIRED
                )
        );

        objectClassInfoBuilder.addAttributeInfo(
                buildAttributeInfo(
                        UserSchema.WECHAT,
                        String.class,
                        null
                )
        );

        objectClassInfoBuilder.addAttributeInfo(
                buildAttributeInfo(
                        UserSchema.PHONE,
                        String.class,
                        AttributeInfo.Subtypes.STRING_JSON,
                        null
                )
        );

        objectClassInfoBuilder.addAttributeInfo(
                buildAttributeInfo(
                        UserSchema.MFA_LEVEL,
                        String.class,
                        AttributeInfo.Subtypes.STRING_JSON,
                        null
                )
        );

        objectClassInfoBuilder.addAttributeInfo(
                buildAttributeInfo(
                        UserSchema.SOURCE,
                        String.class,
                        AttributeInfo.Subtypes.STRING_JSON,
                        null
                )
        );

        objectClassInfoBuilder.addAttributeInfo(
                buildAttributeInfo(
                        UserSchema.GROUPS,
                        String.class,
                        AttributeInfo.Subtypes.STRING_JSON,
                        null,
                        AttributeInfo.Flags.MULTIVALUED
                )
        );

        objectClassInfoBuilder.addAttributeInfo(
                buildAttributeInfo(
                        UserSchema.SYSTEM_ROLES,
                        String.class,
                        AttributeInfo.Subtypes.STRING_JSON,
                        null,
                        AttributeInfo.Flags.MULTIVALUED,
                        AttributeInfo.Flags.NOT_UPDATEABLE,
                        AttributeInfo.Flags.NOT_CREATABLE
                )
        );

        objectClassInfoBuilder.addAttributeInfo(
                buildAttributeInfo(
                        UserSchema.UKEY_SN,
                        String.class,
                        null
                )
        );

        objectClassInfoBuilder.addAttributeInfo(
                buildAttributeInfo(
                        UserSchema.AVATAR_URL,
                        String.class,
                        null
                )
        );

        objectClassInfoBuilder.addAttributeInfo(
                buildAttributeInfo(
                        UserSchema.LABELS,
                        String.class,
                        AttributeInfo.Subtypes.STRING_JSON,
                        null,
                        AttributeInfo.Flags.MULTIVALUED
                )
        );

        objectClassInfoBuilder.addAttributeInfo(
                buildAttributeInfo(
                        UserSchema.IS_SUPERUSER,
                        Boolean.class,
                        null
                )
        );

        objectClassInfoBuilder.addAttributeInfo(
                buildAttributeInfo(
                        UserSchema.IS_SERVICE_ACCOUNT,
                        Boolean.class,
                        null
                )
        );

        objectClassInfoBuilder.addAttributeInfo(
                buildAttributeInfo(
                        UserSchema.IS_VALID,
                        Boolean.class,
                        null
                )
        );

        objectClassInfoBuilder.addAttributeInfo(
                buildAttributeInfo(
                        UserSchema.IS_EXPIRED,
                        Boolean.class,
                        null
                )
        );

        objectClassInfoBuilder.addAttributeInfo(
                buildAttributeInfo(
                        UserSchema.IS_ACTIVE,
                        Boolean.class,
                        null
                )
        );

        objectClassInfoBuilder.addAttributeInfo(
                buildAttributeInfo(
                        UserSchema.IS_OTP_SECRET_KEY_BOUND,
                        Boolean.class,
                        null
                )
        );

        objectClassInfoBuilder.addAttributeInfo(
                buildAttributeInfo(
                        UserSchema.CAN_PUBLIC_KEY_AUTH,
                        Boolean.class,
                        null
                )
        );

        objectClassInfoBuilder.addAttributeInfo(
                buildAttributeInfo(
                        UserSchema.CAN_UKEY_AUTH,
                        Boolean.class,
                        null
                )
        );

        objectClassInfoBuilder.addAttributeInfo(
                buildAttributeInfo(
                        UserSchema.MFA_ENABLED,
                        Boolean.class,
                        null
                )
        );

        objectClassInfoBuilder.addAttributeInfo(
                buildAttributeInfo(
                        UserSchema.NEED_UPDATE_PASSWORD,
                        Boolean.class,
                        null
                )
        );

        objectClassInfoBuilder.addAttributeInfo(
                buildAttributeInfo(
                        UserSchema.IS_FACE_CODE_SET,
                        Boolean.class,
                        null
                )
        );

        objectClassInfoBuilder.addAttributeInfo(
                buildAttributeInfo(
                        UserSchema.MFA_FORCE_ENABLED,
                        Boolean.class,
                        null
                )
        );

        objectClassInfoBuilder.addAttributeInfo(
                buildAttributeInfo(
                        UserSchema.LOGIN_BLOCKED,
                        Boolean.class,
                        null
                )
        );

        objectClassInfoBuilder.addAttributeInfo(
                buildAttributeInfo(
                        UserSchema.DATE_EXPIRED,
                        String.class,
                        null
                )
        );

        objectClassInfoBuilder.addAttributeInfo(
                buildAttributeInfo(
                        UserSchema.DATE_JOINED,
                        String.class,
                        null,
                        AttributeInfo.Flags.NOT_UPDATEABLE,
                        AttributeInfo.Flags.NOT_CREATABLE
                )
        );

        objectClassInfoBuilder.addAttributeInfo(
                buildAttributeInfo(
                        UserSchema.LAST_LOGIN,
                        String.class,
                        null,
                        AttributeInfo.Flags.NOT_UPDATEABLE,
                        AttributeInfo.Flags.NOT_CREATABLE
                )
        );

        objectClassInfoBuilder.addAttributeInfo(
                buildAttributeInfo(
                        UserSchema.DATE_UPDATED,
                        String.class,
                        null,
                        AttributeInfo.Flags.NOT_UPDATEABLE,
                        AttributeInfo.Flags.NOT_CREATABLE
                )
        );

        objectClassInfoBuilder.addAttributeInfo(
                buildAttributeInfo(
                        UserSchema.DATE_API_KEY_LAST_USED,
                        String.class,
                        null,
                        AttributeInfo.Flags.NOT_UPDATEABLE,
                        AttributeInfo.Flags.NOT_CREATABLE
                )
        );

        objectClassInfoBuilder.addAttributeInfo(
                buildAttributeInfo(
                        UserSchema.DATE_PASSWORD_LAST_UPDATED,
                        String.class,
                        null,
                        AttributeInfo.Flags.NOT_UPDATEABLE,
                        AttributeInfo.Flags.NOT_CREATABLE
                )
        );

        objectClassInfoBuilder.addAttributeInfo(
                buildAttributeInfo(
                        UserSchema.CREATED_BY,
                        String.class,
                        null,
                        AttributeInfo.Flags.NOT_UPDATEABLE,
                        AttributeInfo.Flags.NOT_CREATABLE
                )
        );

        objectClassInfoBuilder.addAttributeInfo(
                buildAttributeInfo(
                        UserSchema.UPDATED_BY,
                        String.class,
                        null,
                        AttributeInfo.Flags.NOT_UPDATEABLE,
                        AttributeInfo.Flags.NOT_CREATABLE
                )
        );

        objectClassInfoBuilder.addAttributeInfo(
                buildAttributeInfo(
                        UserSchema.COMMENT,
                        String.class,
                        null
                )
        );
        objectClassInfoBuilder.addAttributeInfo(
                buildAttributeInfo(
                        OperationalAttributes.PASSWORD_NAME,
                        GuardedString.class,
                        null
                )
        );

        return objectClassInfoBuilder.build();
    }
}
