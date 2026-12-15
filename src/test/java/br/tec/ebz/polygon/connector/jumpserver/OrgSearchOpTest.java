package br.tec.ebz.polygon.connector.jumpserver;

import br.tec.ebz.polygon.connector.jumpserver.operations.OrgOperations;
import org.identityconnectors.framework.api.ConnectorFacade;
import org.identityconnectors.framework.common.objects.Attribute;
import org.identityconnectors.framework.common.objects.AttributeBuilder;
import org.identityconnectors.framework.common.objects.ConnectorObject;
import org.identityconnectors.framework.common.objects.Uid;
import org.identityconnectors.framework.common.objects.filter.EqualsFilter;
import org.testng.AssertJUnit;
import org.testng.annotations.Test;

import java.util.List;

public class OrgSearchOpTest extends BaseTestConnection{


    @Test(groups = "SearchOrgTest", priority = 1)
    public void shouldListAllUsersTest() {
        ConnectorFacade facade = getTestConnection();

        ListResultHandler handler = new ListResultHandler();

        facade.search(OrgOperations.OBJECT_CLASS, null, handler, null);

    }

    @Test(groups = "SearchOrgTest", priority = 2)
    public void testShouldFilterOrgByUid() {
        ConnectorFacade facade = getTestConnection();

        ListResultHandler handler = new ListResultHandler();

        Attribute uid = AttributeBuilder.build(Uid.NAME, "00000000-0000-0000-0000-000000000002");
        EqualsFilter filter = new EqualsFilter(uid);

        facade.search(OrgOperations.OBJECT_CLASS, filter, handler, null);

        List<ConnectorObject> objects = handler.getObjects();
        AssertJUnit.assertEquals(1, objects.size());
    }
}
