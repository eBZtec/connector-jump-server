package br.tec.ebz.polygon.connector.jumpserver.helpers;

import br.tec.ebz.polygon.connector.jumpserver.api.valueobjects.IdNameObject;
import br.tec.ebz.polygon.connector.jumpserver.operations.ObjectOperations;
import tools.jackson.databind.json.JsonMapper;

import java.util.ArrayList;
import java.util.List;

public class ObjectTranslator extends ObjectOperations {
    protected static List<IdNameObject> toList(List<String> entries, JsonMapper jsonMapper) {
        if (entries == null) return new ArrayList<>();

        List<IdNameObject> result = new ArrayList<>();

        for (String entry: entries) {
            result.add(IdNameObject.toObject(entry, jsonMapper));
        }

        return result;
    }

    protected static List<String> toJsonList(List<IdNameObject> objects, JsonMapper mapper) {
        List<String> result = new ArrayList<>();

        for (IdNameObject idNameObject: objects) {
            result.add(toJson(idNameObject, mapper));
        }

        return result;
    }

    protected static String toJson(Object object, JsonMapper jsonMapper) {
        if (object == null) return null;

        return jsonMapper.writeValueAsString(object);
    }
}
