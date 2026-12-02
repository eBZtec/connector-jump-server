package br.tec.ebz.polygon.connector.jumpserver.api.entities;

import jakarta.ws.rs.QueryParam;

public class GroupSearchParams {
    @QueryParam("limit")
    private Integer limit;

    @QueryParam("name")
    private String name;

    @QueryParam("offset")
    private Integer offset;

    @QueryParam("order")
    private String order;

    @QueryParam("q")
    private String q;

    public Integer getLimit() {
        return limit;
    }

    public void setLimit(Integer limit) {
        this.limit = limit;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getOffset() {
        return offset;
    }

    public void setOffset(Integer offset) {
        this.offset = offset;
    }

    public String getOrder() {
        return order;
    }

    public void setOrder(String order) {
        this.order = order;
    }

    public String getQ() {
        return q;
    }

    public void setQ(String q) {
        this.q = q;
    }
}
