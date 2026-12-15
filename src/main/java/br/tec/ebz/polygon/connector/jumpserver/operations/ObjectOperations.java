package br.tec.ebz.polygon.connector.jumpserver.operations;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import org.identityconnectors.common.logging.Log;
import org.identityconnectors.common.security.GuardedString;
import org.identityconnectors.framework.common.exceptions.InvalidAttributeValueException;
import org.identityconnectors.framework.common.exceptions.UnknownUidException;
import org.identityconnectors.framework.common.objects.*;


import java.util.*;

public abstract class ObjectOperations {
    private static final Log LOG = Log.getLog(ObjectOperations.class);
    private static final ObjectMapper MAPPER = new ObjectMapper();

    @SuppressWarnings("unchecked")
    protected static <T> T getAttributeValue(String name, Class<T> type, Set<Attribute> attributes) {
        LOG.ok("Processing attribute {0} of the type {1}", name, type.toString());

        Attribute attr = AttributeUtil.find(name, attributes);

        if (attr == null) {
            return null;
        }

        if (String.class.equals(type)) {
            return (T) AttributeUtil.getStringValue(attr);
        } else if (Long.class.equals(type)) {
            return (T) AttributeUtil.getLongValue(attr);
        } else if (Integer.class.equals(type)) {
            return (T) AttributeUtil.getIntegerValue(attr);
        } else if (GuardedString.class.equals(type)) {
            return (T) AttributeUtil.getGuardedStringValue(attr);
        } else if (Boolean.class.equals(type)) {
            return (T) AttributeUtil.getBooleanValue(attr);
        } else if (List.class.equals(type)) {
            return (T) attr.getValue();
        } else if(Date.class.equals(type)) {
            return (T) AttributeUtil.getDateValue(attr);
        } else {
            throw new InvalidAttributeValueException("Unknown value type " + type);
        }
    }

    public static Boolean compareAttributeName(Attribute attr, String attrName) {
        if (attr == null) {
            return null;
        }

        return attr.getName().equalsIgnoreCase(attrName);

    }

    protected static void addAttribute(ConnectorObjectBuilder builder, String attrName, Object value) {
        LOG.info("Processing attribute {0} with value(s) {1}", attrName, value);

        if (value == null) {
            return;
        }

        AttributeBuilder attributeBuilder = new AttributeBuilder();
        attributeBuilder.setName(attrName);

        if (value instanceof Collection) {
            attributeBuilder.addValue((Collection<?>) value);
        } else {
            attributeBuilder.addValue(value);
        }

        builder.addAttribute(attributeBuilder.build());
    }

    protected Set<Attribute> updateObjectAttributes(Uid uid, Set<AttributeDelta> attributes, ConnectorObject oldObject) {

        if (oldObject == null) throw new UnknownUidException("Uid \"" + uid.getUidValue() + "\" não encontrado");

        Set<Attribute> attrsToReplace = new HashSet<>();
        Set<Attribute> attrsToRemove = new HashSet<>();
        Set<Attribute> attrsToAdd = new HashSet<>();

        attributes.forEach(delta -> {

            List<Object> valuesToReplace = delta.getValuesToReplace();
            List<Object> valuesToRemove = delta.getValuesToRemove();
            List<Object> valuesToAdd = delta.getValuesToAdd();

            if (valuesToReplace != null) {
                attrsToReplace.add(AttributeBuilder.build(delta.getName(), valuesToReplace));
            }

            if (valuesToRemove != null) {
                attrsToRemove.add(AttributeBuilder.build(delta.getName(), valuesToRemove));
            }

            if (valuesToAdd != null) {
                attrsToAdd.add(AttributeBuilder.build(delta.getName(), valuesToAdd));
            }
        });

        Set<Attribute> processedAttrs = new HashSet<>(oldObject.getAttributes());

        if (!attrsToReplace.isEmpty()) {
            attrsToReplace.forEach(newAttr -> {

                Attribute oldAttr = AttributeUtil.find(newAttr.getName(), processedAttrs);
                if (oldAttr != null) {
                    processedAttrs.remove(oldAttr);
                }
                processedAttrs.add(newAttr);
            });
        }

        if (!attrsToRemove.isEmpty()) {
            attrsToRemove.forEach(newAttr -> {

                Attribute oldAttr = AttributeUtil.find(newAttr.getName(), processedAttrs);

                if (oldAttr != null) {

                    List<Object> values = new ArrayList<>();

                    if (oldAttr.getValue() != null) {

                        values.addAll(oldAttr.getValue());
                    }

                    List<Object> valuesToRemove = newAttr.getValue();

                    for (Object valueToRemove: valuesToRemove) {
                        removeValue(values, valueToRemove);
                    }
                    processedAttrs.remove(oldAttr);
                    processedAttrs.add(AttributeBuilder.build(oldAttr.getName(), values));
                }
            });
        }

        if (!attrsToAdd.isEmpty()) {
            attrsToAdd.forEach(newAttr -> {

                Attribute oldAttr = AttributeUtil.find(newAttr.getName(), processedAttrs);

                if (oldAttr != null) {
                    List<Object> values = new ArrayList<>();

                    if (oldAttr.getValue() != null) {

                        values.addAll(oldAttr.getValue());
                    }

                    values.addAll(newAttr.getValue());
                    processedAttrs.remove(oldAttr);
                    processedAttrs.add(AttributeBuilder.build(oldAttr.getName(), values));
                } else {

                    processedAttrs.add(newAttr);
                }
            });
        }



        return processedAttrs;
    }

    public static void removeValue(List<Object> list, Object valueToRemove) {
        if (list == null || valueToRemove == null) {
            return;
        }

        if (valueToRemove instanceof String) {
            String trimmed = ((String) valueToRemove).trim();

            if (!trimmed.startsWith("{") && !trimmed.endsWith("}")) {
                list.remove(valueToRemove);
                return;
            }

            try {
                JsonNode criteriaNode = MAPPER.readTree(trimmed);
                if (!criteriaNode.isObject()) {
                    list.remove(valueToRemove);
                    return;
                }

                ObjectNode criteria = (ObjectNode) criteriaNode;

                list.removeIf(item -> matches((String) item, criteria));

            } catch (Exception e) {
                list.remove(valueToRemove);
            }
        }

        list.remove(valueToRemove);

    }

    private static boolean matches(String item, ObjectNode criteria) {
        if (item == null) return false;

        String trimmedItem = item.trim();
        if (!trimmedItem.startsWith("{")) return false;

        try {
            JsonNode itemNode = MAPPER.readTree(trimmedItem);
            if (!itemNode.isObject()) return false;

            Iterator<String> fieldNames = criteria.fieldNames();
            while (fieldNames.hasNext()) {
                String key = fieldNames.next();

                if (!key.equals("id")) {
                    continue;
                }

                JsonNode expected = criteria.get(key);
                JsonNode actual = itemNode.get(key);

                if (actual == null || !actual.equals(expected)) {
                    return false;
                }
            }
            return true;

        } catch (Exception e) {
            return false;
        }
    }
}
