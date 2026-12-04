package br.tec.ebz.polygon.connector.jumpserver.operations;

import br.tec.ebz.polygon.connector.jumpserver.JumpServerConfiguration;
import br.tec.ebz.polygon.connector.jumpserver.api.entities.JumpServerOrg;
import br.tec.ebz.polygon.connector.jumpserver.api.entities.NameSearchParams;
import br.tec.ebz.polygon.connector.jumpserver.api.entities.PaginatedResponse;
import br.tec.ebz.polygon.connector.jumpserver.api.services.OrgsService;
import br.tec.ebz.polygon.connector.jumpserver.helpers.JumpServerFilterTranslator;
import br.tec.ebz.polygon.connector.jumpserver.helpers.JumpServerOrgTranslator;
import br.tec.ebz.polygon.connector.jumpserver.schemas.OrgObjectClass;
import org.identityconnectors.common.logging.Log;
import org.identityconnectors.framework.common.objects.*;
import org.identityconnectors.framework.common.objects.filter.Filter;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class OrgOperations extends ObjectOperations implements Operations<JumpServerOrg> {
    private static final Log LOG = Log.getLog(OrgOperations.class);

    public static final String OBJECT_CLASS_NAME = "org";
    public static final ObjectClass OBJECT_CLASS = new ObjectClass(OBJECT_CLASS_NAME);

    private final JumpServerConfiguration configuration;
    private final OrgsService orgsService;

    public OrgOperations(JumpServerConfiguration configuration, OrgsService orgsService) {
        this.configuration = configuration;
        this.orgsService = orgsService;
    }

    @Override
    public Uid create(Set<Attribute> attributes) {
        return null;
    }

    @Override
    public Set<AttributeDelta> update(Uid uid, Set<AttributeDelta> attributeDeltas) {
        return Set.of();
    }

    @Override
    public void delete(Uid uid) {
        orgsService.delete(uid.getUidValue());
        LOG.ok("Org \"{0}\" deleted.", uid.getUidValue());
    }

    @Override
    public void search(Filter filter, ResultsHandler resultsHandler) {
        if (!JumpServerFilterTranslator.isFilterAttributeNameEqualTo(filter, Uid.NAME)) {
            List<JumpServerOrg> orgs = list(filter);

            for (JumpServerOrg org: orgs) {
                ConnectorObject connectorObject = translate(org);
                if (resultsHandler.handle(connectorObject)) {
                    LOG.ok("User \"{0}\" processed", org.getName());
                }
            }
        } else {
            String id = JumpServerFilterTranslator.toQuery(filter);
            JumpServerOrg org = getByUid(new Uid(id));

            if (org != null) {
                ConnectorObject connectorObject = translate(org);
                if (resultsHandler.handle(connectorObject)) {
                    LOG.ok("Org \"{0}\" processed", org.getName());
                }
            }
        }
    }

    @Override
    public ObjectClassInfo schema() {
        return new OrgObjectClass(OBJECT_CLASS_NAME).schema();
    }

    @Override
    public ConnectorObject translate(JumpServerOrg object) {
        return JumpServerOrgTranslator.translate(object, OBJECT_CLASS);
    }

    @Override
    public JumpServerOrg translate(Set<Attribute> attributes) {
        return null;
    }

    @Override
    public JumpServerOrg getByUid(Uid uid) {
        return orgsService.getById(uid.getUidValue());
    }

    private List<JumpServerOrg> list(Filter filter) {
        int offset = 0;
        List<JumpServerOrg> orgs = new ArrayList<>();
        PaginatedResponse<JumpServerOrg> orgsResult;

        final NameSearchParams nameSearchParams = new NameSearchParams();
        nameSearchParams.setLimit(configuration.getLimit());
        defineSearchQuery(filter, nameSearchParams);

        do {
            nameSearchParams.setOffset(offset);
            orgsResult = orgsService.search(nameSearchParams);
            orgs.addAll(orgsResult.getResults());

            offset = offset + configuration.getLimit();

        } while (orgsResult.getNext() != null);

        return orgs;
    }

    private void defineSearchQuery(Filter filter, NameSearchParams params) {
        String q = JumpServerFilterTranslator.toQuery(filter);

        if (JumpServerFilterTranslator.isFilterAttributeNameEqualTo(filter, Name.NAME)) {
            params.setName(q);
        } else {
            params.setQ(q);
        }
    }
}
