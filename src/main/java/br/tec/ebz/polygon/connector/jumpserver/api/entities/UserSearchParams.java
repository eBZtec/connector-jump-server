package br.tec.ebz.polygon.connector.jumpserver.api.entities;

import jakarta.ws.rs.QueryParam;

public class UserSearchParams extends SearchParams{

    @QueryParam("id")
    private String id;

    @QueryParam("source")
    private String source;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

}
