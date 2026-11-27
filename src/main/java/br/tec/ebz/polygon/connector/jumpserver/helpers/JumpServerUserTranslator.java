package br.tec.ebz.polygon.connector.jumpserver.helpers;

import br.tec.ebz.polygon.connector.jumpserver.api.entities.*;
import br.tec.ebz.polygon.connector.jumpserver.operations.ObjectOperations;
import br.tec.ebz.polygon.connector.jumpserver.schemas.UserSchema;
import org.identityconnectors.framework.common.objects.*;
import tools.jackson.databind.json.JsonMapper;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public abstract class JumpServerUserTranslator extends ObjectOperations {
    public static JumpServerUser translate(Set<Attribute> attributes, JsonMapper jsonMapper) {
        JumpServerUser user = new JumpServerUser();
        user.setId(getAttributeValue(Uid.NAME, String.class, attributes));
        user.setUserName(getAttributeValue(Name.NAME, String.class, attributes));
        user.setName(getAttributeValue(UserSchema.NAME, String.class, attributes));
        user.setEmail(getAttributeValue(UserSchema.MFA_LEVEL, String.class, attributes));
        user.setEmail(getAttributeValue(UserSchema.EMAIL, String.class, attributes));
        user.setWechat(getAttributeValue(UserSchema.WECHAT, String.class, attributes));
        user.setPhone(
                Phone.toObject(
                        getAttributeValue(UserSchema.PHONE, String.class, attributes),
                        jsonMapper
                )
        );
        user.setMfaLevel(
                MfaLevel.toObject(
                        getAttributeValue(UserSchema.MFA_LEVEL, String.class, attributes),
                        jsonMapper
                )
        );
        user.setSource(
                Source.toObject(
                        getAttributeValue(UserSchema.SOURCE, String.class, attributes),
                        jsonMapper
                )
        );
        user.setUkeySn(getAttributeValue(UserSchema.UKEY_SN, String.class, attributes));
        user.setGroups(
                JumpServerUserTranslator.toList(
                        getAttributeValue(UserSchema.GROUPS, List.class, attributes),
                        jsonMapper
                )
        );
        user.setSystemRoles(
                JumpServerUserTranslator.toList(
                        getAttributeValue(UserSchema.SYSTEM_ROLES, List.class, attributes),
                        jsonMapper
                )
        );
        user.setLabels(
                JumpServerUserTranslator.toList(
                        getAttributeValue(UserSchema.LABELS, List.class, attributes),
                        jsonMapper
                )
        );
        user.setServiceAccount(getAttributeValue(UserSchema.IS_SERVICE_ACCOUNT, Boolean.class, attributes));
        user.setSuperuser(getAttributeValue(UserSchema.IS_SUPERUSER, Boolean.class, attributes));
        user.setValid(getAttributeValue(UserSchema.IS_SUPERUSER, Boolean.class, attributes));
        user.setExpired(getAttributeValue(UserSchema.IS_EXPIRED, Boolean.class, attributes));
        user.setActive(getAttributeValue(UserSchema.IS_ACTIVE, Boolean.class, attributes));
        user.setOtpSecretKeyBound(getAttributeValue(UserSchema.IS_OTP_SECRET_KEY_BOUND, Boolean.class, attributes));
        user.setCanPublicKeyAuth(getAttributeValue(UserSchema.CAN_PUBLIC_KEY_AUTH, Boolean.class, attributes));
        user.setCanUkeyAuth(getAttributeValue(UserSchema.CAN_UKEY_AUTH, Boolean.class, attributes));
        user.setMfaEnabled(getAttributeValue(UserSchema.MFA_ENABLED, Boolean.class, attributes));
        user.setNeedUpdatePassword(getAttributeValue(UserSchema.NEED_UPDATE_PASSWORD, Boolean.class, attributes));
        user.setFaceCodeSet(getAttributeValue(UserSchema.IS_FACE_CODE_SET, Boolean.class, attributes));
        user.setMfaEnabled(getAttributeValue(UserSchema.MFA_FORCE_ENABLED, Boolean.class, attributes));
        user.setDateExpired(getAttributeValue(UserSchema.DATE_EXPIRED, String.class, attributes));
        user.setComment(getAttributeValue(UserSchema.COMMENT, String.class, attributes));

        return user;
    }

    private static List<IdNameObject> toList(List<String> entries, JsonMapper jsonMapper) {
        if (entries == null) return new ArrayList<>();

        List<IdNameObject> result = new ArrayList<>();

        for (String entry: entries) {
            result.add(IdNameObject.toObject(entry, jsonMapper));
        }

        return result;
    }

    public static ConnectorObject translate(JumpServerUser user, ObjectClass objectClass, JsonMapper jsonMapper) {
        ConnectorObjectBuilder builder = new ConnectorObjectBuilder();
        builder.setObjectClass(objectClass);

        addAttribute(builder, Uid.NAME, user.getId());
        addAttribute(builder, Name.NAME, user.getUserName());
        addAttribute(builder, UserSchema.NAME, user.getName());
        addAttribute(builder, UserSchema.MFA_LEVEL, toJson(user.getMfaLevel(), jsonMapper));
        addAttribute(builder, UserSchema.SOURCE, toJson(user.getSource(), jsonMapper));
        addAttribute(builder, UserSchema.GROUPS, toJsonList(user.getGroups(), jsonMapper));
        addAttribute(builder, UserSchema.EMAIL, user.getEmail());
        addAttribute(builder, UserSchema.SYSTEM_ROLES, toJsonList(user.getSystemRoles(), jsonMapper));
        addAttribute(builder, UserSchema.WECHAT, user.getWechat());
        addAttribute(builder, UserSchema.PHONE, toJson(user.getPhone(), jsonMapper));
        addAttribute(builder, UserSchema.UKEY_SN, user.getUkeySn());
        addAttribute(builder, UserSchema.AVATAR_URL, user.getAvatarUrl());
        addAttribute(builder, UserSchema.LABELS, toJsonList(user.getLabels(), jsonMapper));
        addAttribute(builder, UserSchema.IS_SUPERUSER, user.getSuperuser());
        addAttribute(builder, UserSchema.IS_SERVICE_ACCOUNT, user.getServiceAccount());
        addAttribute(builder, UserSchema.IS_VALID, user.getValid());
        addAttribute(builder, UserSchema.IS_ACTIVE, user.getActive());
        addAttribute(builder, UserSchema.IS_EXPIRED, user.getExpired());
        addAttribute(builder, UserSchema.IS_OTP_SECRET_KEY_BOUND, user.getOtpSecretKeyBound());
        addAttribute(builder, UserSchema.CAN_PUBLIC_KEY_AUTH, user.getCanPublicKeyAuth());
        addAttribute(builder, UserSchema.CAN_UKEY_AUTH, user.getCanUkeyAuth());
        addAttribute(builder, UserSchema.MFA_ENABLED, user.getMfaEnabled());
        addAttribute(builder, UserSchema.NEED_UPDATE_PASSWORD, user.getNeedUpdatePassword());
        addAttribute(builder, UserSchema.IS_FACE_CODE_SET, user.getFaceCodeSet());
        addAttribute(builder, UserSchema.MFA_FORCE_ENABLED, user.getMfaForceEnabled());
        addAttribute(builder, UserSchema.LOGIN_BLOCKED, user.getLoginBlocked());
        addAttribute(builder, UserSchema.DATE_EXPIRED, user.getDateExpired());
        addAttribute(builder, UserSchema.DATE_JOINED, user.getDateJoined());
        addAttribute(builder, UserSchema.LAST_LOGIN, user.getLastLogin());
        addAttribute(builder, UserSchema.DATE_UPDATED, user.getDateUpdated());
        addAttribute(builder, UserSchema.DATE_API_KEY_LAST_USED, user.getDateApiKeyLastUsed());
        addAttribute(builder, UserSchema.DATE_PASSWORD_LAST_UPDATED, user.getDatePasswordLastUpdated());
        addAttribute(builder, UserSchema.CREATED_BY, user.getCreatedBy());
        addAttribute(builder, UserSchema.UPDATED_BY, user.getUpdatedBy());
        addAttribute(builder, UserSchema.COMMENT, user.getComment());

        return builder.build();
    }

    private static List<String> toJsonList(List<IdNameObject> objects, JsonMapper mapper) {
        List<String> result = new ArrayList<>();

        for (IdNameObject idNameObject: objects) {
            result.add(toJson(idNameObject, mapper));
        }

        return result;
    }

    private static String toJson(Object object, JsonMapper jsonMapper) {
        if (object == null) return null;

        return jsonMapper.writeValueAsString(object);
    }
}
