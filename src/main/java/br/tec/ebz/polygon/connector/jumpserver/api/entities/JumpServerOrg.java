package br.tec.ebz.polygon.connector.jumpserver.api.entities;

import br.tec.ebz.polygon.connector.jumpserver.api.valueobjects.ResourceStatistics;
import com.fasterxml.jackson.annotation.JsonProperty;

public class JumpServerOrg extends JumpServerObject {
    @JsonProperty("resource_statistics")
    private ResourceStatistics resourceStatistics;

    @JsonProperty("is_default")
    private Boolean isDefault;

    @JsonProperty("is_root")
    private Boolean isRoot;

    private Boolean internal;

    public ResourceStatistics getResourceStatistics() {
        if (resourceStatistics == null) return new ResourceStatistics();
        return resourceStatistics;
    }

    public void setResourceStatistics(ResourceStatistics resourceStatistics) {
        this.resourceStatistics = resourceStatistics;
    }

    public Boolean getDefault() {
        return isDefault;
    }

    public void setDefault(Boolean aDefault) {
        isDefault = aDefault;
    }

    public Boolean getRoot() {
        return isRoot;
    }

    public void setRoot(Boolean root) {
        isRoot = root;
    }

    public Boolean getInternal() {
        return internal;
    }

    public void setInternal(Boolean internal) {
        this.internal = internal;
    }
}
