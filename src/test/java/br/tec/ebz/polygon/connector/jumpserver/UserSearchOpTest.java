package br.tec.ebz.polygon.connector.jumpserver;

import br.tec.ebz.polygon.connector.jumpserver.operations.UserOperations;
import br.tec.ebz.polygon.connector.jumpserver.schemas.UserSchema;
import org.identityconnectors.framework.api.ConnectorFacade;
import org.identityconnectors.framework.common.objects.*;
import org.identityconnectors.framework.common.objects.filter.AndFilter;
import org.identityconnectors.framework.common.objects.filter.EqualsFilter;
import org.identityconnectors.framework.common.objects.filter.NotFilter;
import org.testng.AssertJUnit;
import org.testng.annotations.Test;

import java.util.List;

public class UserSearchOpTest extends BaseTestConnection{

    @Test(groups = "SearchUserTest", priority = 1)
    public void shouldListAllUsersTest() {
        ConnectorFacade facade = getTestConnection();

        ListResultHandler handler = new ListResultHandler();

        facade.search(UserOperations.OBJECT_CLASS, null, handler, null);

    }

    @Test(groups = "SearchUserTest", priority = 2)
    public void shouldSearchUserByUid() {
        ConnectorFacade facade = getTestConnection();

        ListResultHandler handler = new ListResultHandler();

        Attribute uid = AttributeBuilder.build(Uid.NAME, "2f445d2b-891f-476c-8507-acab4ffb6620");
        EqualsFilter filter = new EqualsFilter(uid);

        facade.search(UserOperations.OBJECT_CLASS, filter, handler, null);
        List<ConnectorObject> objects = handler.getObjects();
        AssertJUnit.assertEquals(1, objects.size());
    }

    @Test(groups = "SearchUserTest", priority = 3)
    public void shouldSearchUserByName() {
        ConnectorFacade facade = getTestConnection();

        ListResultHandler handler = new ListResultHandler();

        Attribute uid = AttributeBuilder.build(UserSchema.NAME, "lucas.vicente");
        EqualsFilter filter = new EqualsFilter(uid);

        facade.search(UserOperations.OBJECT_CLASS, filter, handler, null);
        List<ConnectorObject> objects = handler.getObjects();
        AssertJUnit.assertEquals(1, objects.size());
    }

    @Test(groups = "SearchUserTest", priority = 4)
    public void shouldReturnAnEmptyListFotUserThatNotExists() {
        ConnectorFacade facade = getTestConnection();

        ListResultHandler handler = new ListResultHandler();

        Attribute uid = AttributeBuilder.build(UserSchema.NAME, "bad.user");
        EqualsFilter filter = new EqualsFilter(uid);

        facade.search(UserOperations.OBJECT_CLASS, filter, handler, null);
        List<ConnectorObject> objects = handler.getObjects();
        AssertJUnit.assertEquals(0, objects.size());
    }

    @Test(groups = "SearchUserTest", priority = 5, expectedExceptions = UnsupportedOperationException.class)
    public void shouldThrownUnsupportedOperationException() {
        String objectClassName = "BAD_OBJECT_CLASS";
        ObjectClass badObjectClass = new ObjectClass(objectClassName);

        ConnectorFacade facade = getTestConnection();

        ListResultHandler handler = new ListResultHandler();

        Attribute uid = AttributeBuilder.build(UserSchema.NAME, "bad.user");
        EqualsFilter filter = new EqualsFilter(uid);

        facade.search(badObjectClass, filter, handler, null);
    }

    @Test(groups = "SearchUserTest", priority = 6)
    public void shouldReturnAllUserEvenIfTheFilterIsNotSupported() {
        ConnectorFacade facade = getTestConnection();

        ListResultHandler handler = new ListResultHandler();

        Attribute uid = AttributeBuilder.build(UserSchema.NAME, "bad.user");
        EqualsFilter filter = new EqualsFilter(uid);
        NotFilter notFilter = new NotFilter(filter);

        facade.search(UserOperations.OBJECT_CLASS, notFilter, handler, null);
        List<ConnectorObject> objects = handler.getObjects();
        AssertJUnit.assertFalse(objects.isEmpty());
    }
}
