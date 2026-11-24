package br.tec.ebz.polygon.connector.jumpserver.api.entities;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record Source(String value, String label) {
}
