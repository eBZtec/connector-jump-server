package br.tec.ebz.polygon.connector.jumpserver.operations;

import org.identityconnectors.framework.common.objects.*;
import org.identityconnectors.framework.common.objects.filter.Filter;

import java.util.Set;

public interface Operations<T> {
    Uid create(Set<Attribute> attributes);

    Set<AttributeDelta> update(Uid uid, Set<AttributeDelta> attributeDeltas);

    void delete(Uid uid);

    void search(Filter filter, ResultsHandler resultsHandler);

    ObjectClassInfo schema();

    ConnectorObject translate(T object);

    T translate(Set<Attribute> attributes);

    T getByUid(Uid uid);
}
