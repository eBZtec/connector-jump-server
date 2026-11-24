package br.tec.ebz.polygon.connector.jumpserver.schemas;

public interface UserSchema {
    String ID = "id";
    String NAME = "name";
    String USERNAME = "username";
    String EMAIL = "email";
    String MFA_LEVEL= "mfa_level";
    String SOURCE_LEVEL= "source_level";
    String GROUPS = "groups";
    String SYSTEM_ROLES = "system_roles";
    String WECHAT = "wechat";
    String PHONE = "phone";
    String UKEY_SN = "ukey_sn";
    String AVATAR_URL = "avatar_url";
    String LABELS = "labels";
    String IS_SUPERUSER = "is_superuser";
    String IS_SERVICE_ACCOUNT = "is_service_account";
    String IS_VALID = "is_valid";
    String IS_EXPIRED = "is_expired";
    String IS_ACTIVE = "is_active";
    String IS_OTP_SECRET_KEY_BOUND = "is_otp_secret_key_bound";
    String CAN_PUBLIC_KEY_AUTH = "can_public_key_auth";
    String CAN_UKEY_AUTH = "can_ukey_auth";
    String MFA_ENABLED = "mfa_enabled";
    String NEED_UPDATE_PASSWORD = "need_updated_update";
    String IS_FACE_CODE_SET = "is_face_code_set";
    String MFA_FORCE_ENABLED = "mfa_force_enabled";
    String LOGIN_BLOCKED = "login_blocked";
    String DATE_EXPIRED = "date_expired";
    String DATE_JOINED = "date_joined";
    String LAST_LOGIN = "last_login";
    String DATE_UPDATED = "date_updated";
    String DATE_API_KEY_LAST_USED = "date_api_key_last_used";
    String DATE_PASSWORD_LAST_UPDATED = "date_password_last_updated";
    String CREATED_BY = "created_by";
    String UPDATED_BY = "updated_by";
    String COMMENT = "comment";

}
