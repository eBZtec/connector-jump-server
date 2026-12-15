package br.tec.ebz.polygon.connector.jumpserver;

import br.tec.ebz.polygon.connector.jumpserver.operations.UserOperations;
import br.tec.ebz.polygon.connector.jumpserver.schemas.UserSchema;
import org.identityconnectors.common.security.GuardedString;
import org.identityconnectors.framework.api.ConnectorFacade;
import org.identityconnectors.framework.common.exceptions.InvalidAttributeValueException;
import org.identityconnectors.framework.common.objects.*;
import org.identityconnectors.framework.common.objects.filter.EqualsFilter;
import org.testng.AssertJUnit;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.util.*;

public class UserCreateOpTest extends BaseTestConnection{

    private String name;
    private String username;
    private String email;

    private static final String GROUP_ID = "51b0a172-a6f3-4d81-a27e-0368e6dfdf9c";
    private static final String password = "Smartway1@";
    private static final GuardedString USER_PASSWORD = new GuardedString(password.toCharArray());

    @BeforeTest
    public void generateId() {
        int randomCode = new Random().nextInt(1000);
        username = "user_" + randomCode;
        email = username + "@example.com";
        name = "User Test " + randomCode;
    }

    @Test(groups = "CreateUserTest", priority = 1)
    public void shouldCreateUserAndThenDeleteTest() {
        ConnectorFacade facade = getTestConnection();

        Set<Attribute> attributes = new HashSet<>();

        attributes.add(AttributeBuilder.build(Name.NAME, username));
        attributes.add(AttributeBuilder.build(UserSchema.NAME, name));
        attributes.add(AttributeBuilder.build(UserSchema.EMAIL, email));
        attributes.add(AttributeBuilder.build(UserSchema.IS_ACTIVE, true));
        attributes.add(AttributeBuilder.build(OperationalAttributes.PASSWORD_NAME, USER_PASSWORD));

        Uid uid = facade.create(UserOperations.OBJECT_CLASS, attributes, null);

        AssertJUnit.assertNotNull(uid);

        facade.delete(UserOperations.OBJECT_CLASS, uid, null);
    }

    @Test(groups = "CreateUserTest", priority = 2, expectedExceptions = InvalidAttributeValueException.class)
    public void shouldNotCreateUserAndThrownInvalidAttributeExceptionDueToEmailFieldNotPresent() {
        ConnectorFacade facade = getTestConnection();

        Set<Attribute> attributes = new HashSet<>();

        attributes.add(AttributeBuilder.build(Name.NAME, username));
        attributes.add(AttributeBuilder.build(UserSchema.NAME, name));
        attributes.add(AttributeBuilder.build(UserSchema.IS_ACTIVE, true));
        attributes.add(AttributeBuilder.build(OperationalAttributes.PASSWORD_NAME, USER_PASSWORD));

        facade.create(UserOperations.OBJECT_CLASS, attributes, null);

    }

    @Test(groups = "CreateUserTest", priority = 1)
    public void shouldCreateUserWithAGroupAndThenDeleteTest() {
        ConnectorFacade facade = getTestConnection();

        String group = "{\"id\": \""+ GROUP_ID +"\"}";
        List<String> groupsToAdd = new ArrayList<>();
        groupsToAdd.add(group);

        Set<Attribute> attributes = new HashSet<>();

        attributes.add(AttributeBuilder.build(Name.NAME, username));
        attributes.add(AttributeBuilder.build(UserSchema.NAME, name));
        attributes.add(AttributeBuilder.build(UserSchema.GROUPS, groupsToAdd));
        attributes.add(AttributeBuilder.build(UserSchema.EMAIL, email));
        attributes.add(AttributeBuilder.build(UserSchema.IS_ACTIVE, true));
        attributes.add(AttributeBuilder.build(OperationalAttributes.PASSWORD_NAME, USER_PASSWORD));

        Uid uid = facade.create(UserOperations.OBJECT_CLASS, attributes, null);

        AssertJUnit.assertNotNull(uid);

        ListResultHandler handler = new ListResultHandler();

        Attribute id = AttributeBuilder.build(Uid.NAME, uid.getUidValue());
        EqualsFilter filter = new EqualsFilter(id);

        facade.search(UserOperations.OBJECT_CLASS, filter, handler, null);
        List<ConnectorObject> objects = handler.getObjects();
        AssertJUnit.assertEquals(1, objects.size());

        facade.delete(UserOperations.OBJECT_CLASS, uid, null);
    }
}
