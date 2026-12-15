package br.tec.ebz.polygon.connector.jumpserver.api.valueobjects;

import com.fasterxml.jackson.annotation.JsonProperty;

public class ResourceStatistics {
    @JsonProperty("users_amount")
    private Integer usersAmount;

    @JsonProperty("groups_amount")
    private Integer groupsAmount;

    @JsonProperty("assets_amount")
    private Integer assetsAmount;

    @JsonProperty("zones_amount")
    private Integer zonesAmount;

    @JsonProperty("gateways_amount")
    private Integer gatewaysAmount;

    @JsonProperty("asset_perms_amount")
    private Integer assetPermsAmount;

    @JsonProperty("nodes_amount")
    private Integer nodesAmount;

    public Integer getNodesAmount() {
        return nodesAmount;
    }

    public void setNodesAmount(Integer nodesAmount) {
        this.nodesAmount = nodesAmount;
    }

    public Integer getUsersAmount() {
        return usersAmount;
    }

    public void setUsersAmount(Integer usersAmount) {
        this.usersAmount = usersAmount;
    }

    public Integer getGroupsAmount() {
        return groupsAmount;
    }

    public void setGroupsAmount(Integer groupsAmount) {
        this.groupsAmount = groupsAmount;
    }

    public Integer getZonesAmount() {
        return zonesAmount;
    }

    public void setZonesAmount(Integer zonesAmount) {
        this.zonesAmount = zonesAmount;
    }

    public Integer getAssetsAmount() {
        return assetsAmount;
    }

    public void setAssetsAmount(Integer assetsAmount) {
        this.assetsAmount = assetsAmount;
    }

    public Integer getGatewaysAmount() {
        return gatewaysAmount;
    }

    public void setGatewaysAmount(Integer gatewaysAmount) {
        this.gatewaysAmount = gatewaysAmount;
    }

    public Integer getAssetPermsAmount() {
        return assetPermsAmount;
    }

    public void setAssetPermsAmount(Integer assetPermsAmount) {
        this.assetPermsAmount = assetPermsAmount;
    }
}
