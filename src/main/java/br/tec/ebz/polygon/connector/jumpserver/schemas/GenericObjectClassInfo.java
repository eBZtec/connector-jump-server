package br.tec.ebz.polygon.connector.jumpserver.schemas;

import org.identityconnectors.framework.common.objects.AttributeInfo;
import org.identityconnectors.framework.common.objects.AttributeInfoBuilder;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public abstract class GenericObjectClassInfo {
    protected AttributeInfo buildAttributeInfo(String name, Class type, String nativeName, AttributeInfo.Flags... flags) {
        AttributeInfoBuilder aib = getAttributeBuilder(name, type, nativeName, flags);

        return aib.build();
    }

    protected AttributeInfo buildAttributeInfo(String name, Class type, AttributeInfo.Subtypes subtypes, String nativeName, AttributeInfo.Flags... flags) {
        AttributeInfoBuilder aib = getAttributeBuilder(name, type, nativeName, flags);
        aib.setSubtype(subtypes);

        return aib.build();
    }

    private AttributeInfoBuilder getAttributeBuilder(String name, Class type, String nativeName, AttributeInfo.Flags... flags) {
        AttributeInfoBuilder aib = new AttributeInfoBuilder(name);
        aib.setType(type);

        if (nativeName == null) {
            nativeName = name;
        }

        aib.setNativeName(nativeName);

        if (flags.length != 0) {
            Set<AttributeInfo.Flags> set = new HashSet<>();
            set.addAll(Arrays.asList(flags));
            aib.setFlags(set);
        }

        return aib;
    }
}
