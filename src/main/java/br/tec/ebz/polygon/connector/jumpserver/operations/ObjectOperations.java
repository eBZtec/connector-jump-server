package br.tec.ebz.polygon.connector.jumpserver.operations;

import org.identityconnectors.common.logging.Log;
import org.identityconnectors.common.security.GuardedString;
import org.identityconnectors.framework.common.exceptions.InvalidAttributeValueException;
import org.identityconnectors.framework.common.objects.Attribute;
import org.identityconnectors.framework.common.objects.AttributeBuilder;
import org.identityconnectors.framework.common.objects.AttributeUtil;
import org.identityconnectors.framework.common.objects.ConnectorObjectBuilder;

import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.Set;

public abstract class ObjectOperations {
    private static final Log LOG = Log.getLog(ObjectOperations.class);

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

    protected void addAttribute(ConnectorObjectBuilder builder, String attrName, Object value) {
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
}
