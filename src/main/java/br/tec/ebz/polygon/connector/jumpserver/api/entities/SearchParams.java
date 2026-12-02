package br.tec.ebz.polygon.connector.jumpserver.api.entities;

import jakarta.ws.rs.QueryParam;

public class SearchParams {
    @QueryParam("q")
    private String q;

    @QueryParam("offset")
    private Integer offset;

    @QueryParam("order")
    private String order;

    @QueryParam("limit")
    private Integer limit;

    public String getQ() {
        return q;
    }

    public void setQ(String q) {
        this.q = q;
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

    public Integer getLimit() {
        return limit;
    }

    public void setLimit(Integer limit) {
        this.limit = limit;
    }
}
