package br.tec.ebz.polygon.connector.jumpserver.api.entities;

import br.tec.ebz.polygon.connector.jumpserver.api.valueobjects.IdNameObject;
import br.tec.ebz.polygon.connector.jumpserver.api.valueobjects.MfaLevel;
import br.tec.ebz.polygon.connector.jumpserver.api.valueobjects.Phone;
import br.tec.ebz.polygon.connector.jumpserver.api.valueobjects.Source;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class JumpServerUser {
    private String id;
    private String name;

    @JsonProperty("username")
    private String userName;

    @JsonProperty("mfa_level")
    private MfaLevel mfaLevel;

    private Source source;
    private List<IdNameObject> groups;

    @JsonProperty("system_roles")
    private List<IdNameObject> systemRoles;

    private String email;
    private String wechat;
    private Phone phone;

    @JsonProperty("ukey_sn")
    private String ukeySn;

    @JsonProperty("avatar_url")
    private String avatarUrl;

    private List<IdNameObject> labels;

    @JsonProperty("is_superuser")
    private Boolean isSuperuser;

    @JsonProperty("is_service_account")
    private Boolean isServiceAccount;

    @JsonProperty("is_valid")
    private Boolean isValid;

    @JsonProperty("is_expired")
    private Boolean isExpired;

    @JsonProperty("is_active")
    private Boolean isActive;

    @JsonProperty("is_otp_secret_key_bound")
    private Boolean isOtpSecretKeyBound;

    @JsonProperty("can_public_key_auth")
    private Boolean canPublicKeyAuth;

    @JsonProperty("can_ukey_auth")
    private Boolean canUkeyAuth;

    @JsonProperty("mfa_enabled")
    private Boolean mfaEnabled;

    @JsonProperty("need_update_password")
    private Boolean needUpdatePassword;

    @JsonProperty("is_face_code_set")
    private Boolean isFaceCodeSet;

    @JsonProperty("mfa_force_enabled")
    private Boolean mfaForceEnabled;

    @JsonProperty("login_blocked")
    private Boolean loginBlocked;

    @JsonProperty("date_expired")
    private String dateExpired;

    @JsonProperty("date_joined")
    private String dateJoined;

    @JsonProperty("last_login")
    private String lastLogin;

    @JsonProperty("date_updated")
    private String dateUpdated;

    @JsonProperty("date_api_key_last_used")
    private String dateApiKeyLastUsed;

    @JsonProperty("date_password_last_updated")
    private String datePasswordLastUpdated;

    @JsonProperty("created_by")
    private String createdBy;

    @JsonProperty("updated_by")
    private String updatedBy;

    private String comment;

    private String password;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public MfaLevel getMfaLevel() {
        return mfaLevel;
    }

    public void setMfaLevel(MfaLevel mfaLevel) {
        this.mfaLevel = mfaLevel;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public Source getSource() {
        return source;
    }

    public void setSource(Source source) {
        this.source = source;
    }

    public List<IdNameObject> getGroups() {
        if (groups == null) {
            return new ArrayList<>();
        }
        return groups;
    }

    public void setGroups(List<IdNameObject> groups) {
        this.groups = groups;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public List<IdNameObject> getSystemRoles() {
        if (systemRoles == null) {
            return new ArrayList<>();
        }
        return systemRoles;
    }

    public void setSystemRoles(List<IdNameObject> systemRoles) {
        this.systemRoles = systemRoles;
    }

    public String getWechat() {
        return wechat;
    }

    public void setWechat(String wechat) {
        this.wechat = wechat;
    }

    public Phone getPhone() {
        return phone;
    }

    public void setPhone(Phone phone) {
        this.phone = phone;
    }

    public String getUkeySn() {
        return ukeySn;
    }

    public void setUkeySn(String ukeySn) {
        this.ukeySn = ukeySn;
    }

    public String getAvatarUrl() {
        return avatarUrl;
    }

    public void setAvatarUrl(String avatarUrl) {
        this.avatarUrl = avatarUrl;
    }

    public List<IdNameObject> getLabels() {
        if (labels == null) return new ArrayList<>();

        return labels;
    }

    public void setLabels(List<IdNameObject> labels) {
        this.labels = labels;
    }

    public Boolean getSuperuser() {
        return isSuperuser;
    }

    public void setSuperuser(Boolean superuser) {
        isSuperuser = superuser;
    }

    public Boolean getServiceAccount() {
        return isServiceAccount;
    }

    public void setServiceAccount(Boolean serviceAccount) {
        isServiceAccount = serviceAccount;
    }

    public Boolean getValid() {
        return isValid;
    }

    public void setValid(Boolean valid) {
        isValid = valid;
    }

    public Boolean getExpired() {
        return isExpired;
    }

    public void setExpired(Boolean expired) {
        isExpired = expired;
    }

    public Boolean getActive() {
        return isActive;
    }

    public void setActive(Boolean active) {
        isActive = active;
    }

    public Boolean getOtpSecretKeyBound() {
        return isOtpSecretKeyBound;
    }

    public void setOtpSecretKeyBound(Boolean otpSecretKeyBound) {
        isOtpSecretKeyBound = otpSecretKeyBound;
    }

    public Boolean getCanPublicKeyAuth() {
        return canPublicKeyAuth;
    }

    public void setCanPublicKeyAuth(Boolean canPublicKeyAuth) {
        this.canPublicKeyAuth = canPublicKeyAuth;
    }

    public Boolean getCanUkeyAuth() {
        return canUkeyAuth;
    }

    public void setCanUkeyAuth(Boolean canUkeyAuth) {
        this.canUkeyAuth = canUkeyAuth;
    }

    public Boolean getMfaEnabled() {
        return mfaEnabled;
    }

    public void setMfaEnabled(Boolean mfaEnabled) {
        this.mfaEnabled = mfaEnabled;
    }

    public Boolean getNeedUpdatePassword() {
        return needUpdatePassword;
    }

    public void setNeedUpdatePassword(Boolean needUpdatePassword) {
        this.needUpdatePassword = needUpdatePassword;
    }

    public Boolean getFaceCodeSet() {
        return isFaceCodeSet;
    }

    public void setFaceCodeSet(Boolean faceCodeSet) {
        isFaceCodeSet = faceCodeSet;
    }

    public Boolean getMfaForceEnabled() {
        return mfaForceEnabled;
    }

    public void setMfaForceEnabled(Boolean mfaForceEnabled) {
        this.mfaForceEnabled = mfaForceEnabled;
    }

    public Boolean getLoginBlocked() {
        return loginBlocked;
    }

    public void setLoginBlocked(Boolean loginBlocked) {
        this.loginBlocked = loginBlocked;
    }

    public String getDateExpired() {
        return dateExpired;
    }

    public void setDateExpired(String dateExpired) {
        this.dateExpired = dateExpired;
    }

    public String getDateJoined() {
        return dateJoined;
    }

    public void setDateJoined(String dateJoined) {
        this.dateJoined = dateJoined;
    }

    public String getLastLogin() {
        return lastLogin;
    }

    public void setLastLogin(String lastLogin) {
        this.lastLogin = lastLogin;
    }

    public String getDateUpdated() {
        return dateUpdated;
    }

    public void setDateUpdated(String dateUpdated) {
        this.dateUpdated = dateUpdated;
    }

    public String getDateApiKeyLastUsed() {
        return dateApiKeyLastUsed;
    }

    public void setDateApiKeyLastUsed(String dateApiKeyLastUsed) {
        this.dateApiKeyLastUsed = dateApiKeyLastUsed;
    }

    public String getDatePasswordLastUpdated() {
        return datePasswordLastUpdated;
    }

    public void setDatePasswordLastUpdated(String datePasswordLastUpdated) {
        this.datePasswordLastUpdated = datePasswordLastUpdated;
    }

    public String getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public String getUpdatedBy() {
        return updatedBy;
    }

    public void setUpdatedBy(String updatedBy) {
        this.updatedBy = updatedBy;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    @Override
    public boolean equals(Object object) {
        if (!(object instanceof JumpServerUser user)) return false;
        return Objects.equals(getId(), user.getId()) && Objects.equals(getName(), user.getName()) && Objects.equals(getUserName(), user.getUserName()) && Objects.equals(getMfaLevel(), user.getMfaLevel()) && Objects.equals(getSource(), user.getSource()) && Objects.equals(getGroups(), user.getGroups()) && Objects.equals(getSystemRoles(), user.getSystemRoles()) && Objects.equals(getEmail(), user.getEmail()) && Objects.equals(getWechat(), user.getWechat()) && Objects.equals(getPhone(), user.getPhone()) && Objects.equals(getUkeySn(), user.getUkeySn()) && Objects.equals(getAvatarUrl(), user.getAvatarUrl()) && Objects.equals(getLabels(), user.getLabels()) && Objects.equals(isSuperuser, user.isSuperuser) && Objects.equals(isServiceAccount, user.isServiceAccount) && Objects.equals(isValid, user.isValid) && Objects.equals(isExpired, user.isExpired) && Objects.equals(isActive, user.isActive) && Objects.equals(isOtpSecretKeyBound, user.isOtpSecretKeyBound) && Objects.equals(getCanPublicKeyAuth(), user.getCanPublicKeyAuth()) && Objects.equals(getCanUkeyAuth(), user.getCanUkeyAuth()) && Objects.equals(getMfaEnabled(), user.getMfaEnabled()) && Objects.equals(getNeedUpdatePassword(), user.getNeedUpdatePassword()) && Objects.equals(isFaceCodeSet, user.isFaceCodeSet) && Objects.equals(getMfaForceEnabled(), user.getMfaForceEnabled()) && Objects.equals(getLoginBlocked(), user.getLoginBlocked()) && Objects.equals(getDateExpired(), user.getDateExpired()) && Objects.equals(getDateJoined(), user.getDateJoined()) && Objects.equals(getLastLogin(), user.getLastLogin()) && Objects.equals(getDateUpdated(), user.getDateUpdated()) && Objects.equals(getDateApiKeyLastUsed(), user.getDateApiKeyLastUsed()) && Objects.equals(getDatePasswordLastUpdated(), user.getDatePasswordLastUpdated()) && Objects.equals(getCreatedBy(), user.getCreatedBy()) && Objects.equals(getUpdatedBy(), user.getUpdatedBy()) && Objects.equals(getComment(), user.getComment());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getId(), getName(), getUserName(), getMfaLevel(), getSource(), getGroups(), getSystemRoles(), getEmail(), getWechat(), getPhone(), getUkeySn(), getAvatarUrl(), getLabels(), isSuperuser, isServiceAccount, isValid, isExpired, isActive, isOtpSecretKeyBound, getCanPublicKeyAuth(), getCanUkeyAuth(), getMfaEnabled(), getNeedUpdatePassword(), isFaceCodeSet, getMfaForceEnabled(), getLoginBlocked(), getDateExpired(), getDateJoined(), getLastLogin(), getDateUpdated(), getDateApiKeyLastUsed(), getDatePasswordLastUpdated(), getCreatedBy(), getUpdatedBy(), getComment());
    }

    @Override
    public String toString() {
        return "JumpServerUser{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", userName='" + userName + '\'' +
                ", mfaLevel=" + mfaLevel +
                ", source=" + source +
                ", groups=" + groups +
                ", systemRoles=" + systemRoles +
                ", email='" + email + '\'' +
                ", wechat='" + wechat + '\'' +
                ", phone='" + phone + '\'' +
                ", ukeySn='" + ukeySn + '\'' +
                ", avatarUrl='" + avatarUrl + '\'' +
                ", labels=" + labels +
                ", isSuperuser=" + isSuperuser +
                ", isServiceAccount=" + isServiceAccount +
                ", isValid=" + isValid +
                ", isExpired=" + isExpired +
                ", isActive=" + isActive +
                ", isOtpSecretKeyBound=" + isOtpSecretKeyBound +
                ", canPublicKeyAuth=" + canPublicKeyAuth +
                ", canUkeyAuth=" + canUkeyAuth +
                ", mfaEnabled=" + mfaEnabled +
                ", needUpdatePassword=" + needUpdatePassword +
                ", isFaceCodeSet=" + isFaceCodeSet +
                ", mfaForceEnabled=" + mfaForceEnabled +
                ", loginBlocked=" + loginBlocked +
                ", dateExpired='" + dateExpired + '\'' +
                ", dateJoined='" + dateJoined + '\'' +
                ", lastLogin='" + lastLogin + '\'' +
                ", dateUpdated='" + dateUpdated + '\'' +
                ", dateApiKeyLastUsed='" + dateApiKeyLastUsed + '\'' +
                ", datePasswordLastUpdated='" + datePasswordLastUpdated + '\'' +
                ", createdBy='" + createdBy + '\'' +
                ", updatedBy='" + updatedBy + '\'' +
                ", comment='" + comment + '\'' +
                '}';
    }
}
