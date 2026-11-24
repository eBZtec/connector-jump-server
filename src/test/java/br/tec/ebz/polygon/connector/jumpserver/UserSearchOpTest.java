package br.tec.ebz.polygon.connector.jumpserver;

import br.tec.ebz.polygon.connector.jumpserver.operations.UserOperations;
import br.tec.ebz.polygon.connector.jumpserver.schemas.UserSchema;
import org.identityconnectors.framework.api.ConnectorFacade;
import org.identityconnectors.framework.common.objects.Attribute;
import org.identityconnectors.framework.common.objects.AttributeBuilder;
import org.identityconnectors.framework.common.objects.ConnectorObject;
import org.identityconnectors.framework.common.objects.Uid;
import org.identityconnectors.framework.common.objects.filter.EqualsFilter;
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

        Attribute uid = AttributeBuilder.build(UserSchema.NAME, "i.dont.exist");
        EqualsFilter filter = new EqualsFilter(uid);

        facade.search(UserOperations.OBJECT_CLASS, filter, handler, null);
        List<ConnectorObject> objects = handler.getObjects();
        AssertJUnit.assertEquals(0, objects.size());
    }
}
