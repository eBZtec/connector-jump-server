package br.tec.ebz.polygon.connector.jumpserver.api.entities;

import jakarta.ws.rs.QueryParam;

public class GroupSearchParams extends SearchParams{

    @QueryParam("name")
    private String name;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

}
