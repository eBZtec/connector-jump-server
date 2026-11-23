package br.tec.ebz.polygon.connector.jumpserver.api.entities;

import jakarta.ws.rs.QueryParam;

public class UserSearchParams {
    @QueryParam("q")
    private String q;

    @QueryParam("id")
    private String id;

    @QueryParam("source")
    private String source;

    @QueryParam("limit")
    private Integer limit;

    @QueryParam("order")
    private String order;

    @QueryParam("offset")
    private Integer offset;

    public Integer getOffset() {
        return offset;
    }

    public void setOffset(Integer offset) {
        this.offset = offset;
    }

    public String getQ() {
        return q;
    }

    public void setQ(String q) {
        this.q = q;
    }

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

    public Integer getLimit() {
        return limit;
    }

    public void setLimit(Integer limit) {
        this.limit = limit;
    }

    public String getOrder() {
        return order;
    }

    public void setOrder(String order) {
        this.order = order;
    }
}
