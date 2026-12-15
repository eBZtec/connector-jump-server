package br.tec.ebz.polygon.connector.jumpserver.api.entities;

import br.tec.ebz.polygon.connector.jumpserver.api.valueobjects.IdNameObject;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class JumpServerUserGroup {
    private String id;
    private String name;
    private List<IdNameObject> users;
    private List<IdNameObject> labels;

    @JsonProperty("org_id")
    private String orgId;

    @JsonProperty("org_name")
    private String orgName;

    @JsonProperty("date_created")
    private String dateCreated;

    private String comment;

    @JsonProperty("created_by")
    private String createdBy;

    @JsonProperty("users_amount")
    private Integer usersAmount;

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

    public List<IdNameObject> getUsers() {
        if (users == null) return new ArrayList<>();

        return users;
    }

    public void setUsers(List<IdNameObject> users) {
        this.users = users;
    }

    public List<IdNameObject> getLabels() {
        if (labels == null) return new ArrayList<>();

        return labels;
    }

    public void setLabels(List<IdNameObject> labels) {
        this.labels = labels;
    }

    public String getOrgId() {
        return orgId;
    }

    public void setOrgId(String orgId) {
        this.orgId = orgId;
    }

    public String getOrgName() {
        return orgName;
    }

    public void setOrgName(String orgName) {
        this.orgName = orgName;
    }

    public String getDateCreated() {
        return dateCreated;
    }

    public void setDateCreated(String dateCreated) {
        this.dateCreated = dateCreated;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    public String getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public Integer getUsersAmount() {
        return usersAmount;
    }

    public void setUsersAmount(Integer usersAmount) {
        this.usersAmount = usersAmount;
    }
}
