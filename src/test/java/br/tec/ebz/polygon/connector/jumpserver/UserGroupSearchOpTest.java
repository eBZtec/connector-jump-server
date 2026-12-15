package br.tec.ebz.polygon.connector.jumpserver;

import br.tec.ebz.polygon.connector.jumpserver.operations.UserGroupOperations;
import org.identityconnectors.framework.api.ConnectorFacade;
import org.identityconnectors.framework.common.exceptions.UnknownUidException;
import org.identityconnectors.framework.common.objects.Attribute;
import org.identityconnectors.framework.common.objects.AttributeBuilder;
import org.identityconnectors.framework.common.objects.Uid;
import org.identityconnectors.framework.common.objects.filter.EqualsFilter;
import org.testng.Assert;
import org.testng.annotations.Test;

public class UserGroupSearchOpTest extends BaseTestConnection{

    @Test(groups = "TestUserGroupSearch", priority = 1)
    public void testListAllUserGroups() {
        ConnectorFacade facade = getTestConnection();

        ListResultHandler handler = new ListResultHandler();

        facade.search(UserGroupOperations.OBJECT_CLASS, null, handler, null);

        Assert.assertNotEquals(handler.getObjects().size(), 0);
    }

    @Test(groups = "TestUserGroupSearch", priority = 2)
    public void testFilterGroupById() {
        ConnectorFacade facade = getTestConnection();

        ListResultHandler handler = new ListResultHandler();

        Attribute uid = AttributeBuilder.build(Uid.NAME, "0b3348bc-5fa6-4299-ae3c-31ea08f5bbe1");
        EqualsFilter filter = new EqualsFilter(uid);

        facade.search(UserGroupOperations.OBJECT_CLASS, filter, handler, null);

        Assert.assertNotEquals(handler.getObjects().size(), 0);
    }

    @Test(groups = "TestUserGroupSearch", priority = 3, expectedExceptions = UnknownUidException.class)
    public void testShouldReturnEmptyListIfTheGroupDoesNotExists() {
        ConnectorFacade facade = getTestConnection();

        ListResultHandler handler = new ListResultHandler();

        Attribute uid = AttributeBuilder.build(Uid.NAME, "00000000-0000-0000-0000-000000000000");
        EqualsFilter filter = new EqualsFilter(uid);

        facade.search(UserGroupOperations.OBJECT_CLASS, filter, handler, null);
    }
}
