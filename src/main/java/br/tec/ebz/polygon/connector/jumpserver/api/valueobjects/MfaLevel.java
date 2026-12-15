package br.tec.ebz.polygon.connector.jumpserver.api.valueobjects;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import tools.jackson.databind.json.JsonMapper;

@JsonIgnoreProperties(ignoreUnknown = true)
public record MfaLevel(Integer value, String label) {
    public static MfaLevel toObject(String json, JsonMapper mapper) {
        if (json == null) return null;

        return mapper.readValue(json, MfaLevel.class);
    }
}
