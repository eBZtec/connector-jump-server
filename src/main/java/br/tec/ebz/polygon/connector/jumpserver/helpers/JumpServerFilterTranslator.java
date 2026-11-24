package br.tec.ebz.polygon.connector.jumpserver.helpers;

import br.tec.ebz.polygon.connector.jumpserver.operations.ObjectOperations;
import org.identityconnectors.framework.common.objects.Attribute;
import org.identityconnectors.framework.common.objects.Name;
import org.identityconnectors.framework.common.objects.Uid;
import org.identityconnectors.framework.common.objects.filter.EqualsFilter;
import org.identityconnectors.framework.common.objects.filter.Filter;

import java.util.List;
import java.util.Set;

public class JumpServerFilterTranslator {
    private static final Set<String> SEARCHABLE_ATTRIBUTES = Set.of(
            Uid.NAME,
            Name.NAME,
            "username",
            "name",
            "email",
            "mail",
            "emailAddress",
            "displayName",
            "fullName",
            "givenName",
            "familyName"
    );

    public static String toQuery(Filter filter) {
        if (filter == null) {
            return null;
        }

        if (filter instanceof EqualsFilter equalsFilter) {
            return fromEqualsFilter(equalsFilter);
        }

        return null;
    }

    public static Boolean isFilterAttributeNameEqualTo(Filter filter, String attrName) {
        if (filter == null) {
            return Boolean.FALSE;
        }

        if (filter instanceof EqualsFilter equalsFilter) {
            return ObjectOperations.compareAttributeName(equalsFilter.getAttribute(), attrName);
        }

        return Boolean.FALSE;
    }


    private static String fromEqualsFilter(EqualsFilter filter) {
        Attribute attribute = filter.getAttribute();
        if (attribute == null) {
            return null;
        }

        List<Object> values = attribute.getValue();

        if (values == null || values.isEmpty()) {
            return null;
        }

        Object value = values.get(0);
        if (value == null) {
            return null;
        }

        String stringValue = value.toString().trim();
        if (stringValue.isEmpty()) {
            return null;
        }

        if (SEARCHABLE_ATTRIBUTES.contains(attribute.getName())) {
            return stringValue;
        }

        return null;
    }
}
