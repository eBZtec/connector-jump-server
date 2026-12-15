package br.tec.ebz.polygon.connector.jumpserver.api.valueobjects;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import tools.jackson.databind.json.JsonMapper;

@JsonIgnoreProperties(ignoreUnknown = true)
public record Phone(String code, String phone) {
    public static Phone toObject(String json, JsonMapper mapper) {
        if (json == null) return null;

        return mapper.readValue(json, Phone.class);
    }
}
