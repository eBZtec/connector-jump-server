package br.tec.ebz.polygon.connector.jumpserver.api.entities;

import com.fasterxml.jackson.annotation.JsonProperty;

public class JumpServerObject {

    private String id;
    private String name;

    @JsonProperty("date_created")
    private String dateCreated;

    @JsonProperty("created_by")
    private String createdBy;

    private String comment;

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

    public String getDateCreated() {
        return dateCreated;
    }

    public void setDateCreated(String dateCreated) {
        this.dateCreated = dateCreated;
    }

    public String getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }
}
