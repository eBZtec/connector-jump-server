package br.tec.ebz.polygon.connector.jumpserver.operations;

import br.tec.ebz.polygon.connector.jumpserver.JumpServerConfiguration;
import br.tec.ebz.polygon.connector.jumpserver.api.entities.*;
import br.tec.ebz.polygon.connector.jumpserver.api.services.UsersService;
import br.tec.ebz.polygon.connector.jumpserver.helpers.JumpServerFilterTranslator;
import br.tec.ebz.polygon.connector.jumpserver.schemas.UserSchema;
import com.evolveum.polygon.common.GuardedStringAccessor;
import com.fasterxml.jackson.core.JsonProcessingException;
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
        return null;
    }

    @Override
    public ConnectorObject translate(JumpServerUser user) {
        ConnectorObjectBuilder builder = new ConnectorObjectBuilder();
        builder.setObjectClass(OBJECT_CLASS);

        addAttribute(builder, Uid.NAME, user.getId());
        addAttribute(builder, Name.NAME, user.getUserName());
        addAttribute(builder, UserSchema.NAME, user.getName());
        addAttribute(builder, UserSchema.MFA_LEVEL, toJson(user.getMfaLevel()));
        addAttribute(builder, UserSchema.SOURCE, toJson(user.getSource()));
        addAttribute(builder, UserSchema.GROUPS, toJson(user.getGroups()));
        addAttribute(builder, UserSchema.EMAIL, user.getEmail());
        addAttribute(builder, UserSchema.SYSTEM_ROLES, toJson(user.getSystemRoles()));
        addAttribute(builder, UserSchema.WECHAT, user.getWechat());
        addAttribute(builder, UserSchema.PHONE, toJson(user.getPhone()));
        addAttribute(builder, UserSchema.UKEY_SN, user.getUkeySn());
        addAttribute(builder, UserSchema.AVATAR_URL, user.getAvatarUrl());
        addAttribute(builder, UserSchema.LABELS, toJson(user.getLabels()));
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

    @Override
    public JumpServerUser translate(Set<Attribute> attributes) {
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
                toList(
                        getAttributeValue(UserSchema.GROUPS, List.class, attributes)
                )
        );
        user.setSystemRoles(
                toList(
                        getAttributeValue(UserSchema.SYSTEM_ROLES, List.class, attributes)
                )
        );
        user.setLabels(
                toList(
                        getAttributeValue(UserSchema.SYSTEM_ROLES, List.class, attributes)
                )
        );
        user.setServiceAccount(getAttributeValue(UserSchema.IS_SERVICE_ACCOUNT, Boolean.class, attributes));
        user.setActive(getAttributeValue(UserSchema.IS_ACTIVE, Boolean.class, attributes));
        user.setNeedUpdatePassword(getAttributeValue(UserSchema.NEED_UPDATE_PASSWORD, Boolean.class, attributes));
        user.setDateExpired(getAttributeValue(UserSchema.DATE_EXPIRED, String.class, attributes));
        user.setComment(getAttributeValue(UserSchema.COMMENT, String.class, attributes));

        return user;
    }

    private List<IdNameObject> toList(List<String> entries) {
        if (entries == null) return new ArrayList<>();

        List<IdNameObject> result = new ArrayList<>();

        for (String entry: entries) {
            result.add(IdNameObject.toObject(entry, jsonMapper));
        }

        return result;
    }

    private String toJson(Object object) {
        return jsonMapper.writeValueAsString(object);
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
