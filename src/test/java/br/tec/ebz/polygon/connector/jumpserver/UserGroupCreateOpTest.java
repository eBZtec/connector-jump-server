package br.tec.ebz.polygon.connector.jumpserver;

import br.tec.ebz.polygon.connector.jumpserver.operations.UserGroupOperations;
import br.tec.ebz.polygon.connector.jumpserver.schemas.UserGroupSchema;
import org.identityconnectors.framework.api.ConnectorFacade;
import org.identityconnectors.framework.common.exceptions.InvalidAttributeValueException;
import org.identityconnectors.framework.common.objects.Attribute;
import org.identityconnectors.framework.common.objects.AttributeBuilder;
import org.identityconnectors.framework.common.objects.Name;
import org.identityconnectors.framework.common.objects.Uid;
import org.testng.AssertJUnit;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.util.HashSet;
import java.util.Random;
import java.util.Set;

public class UserGroupCreateOpTest extends BaseTestConnection{

    private String name;
    private static final String ORG_ID = "00000000-0000-0000-0000-000000000002";

    @BeforeTest
    public void generateId() {
        int randomCode = new Random().nextInt(1000);
        name = "Group Test " + randomCode;
    }

    @Test(groups = "UserCreateOpTest", priority = 1)
    public void testShouldCreateUserGroup() {
        ConnectorFacade facade = getTestConnection();

        Set<Attribute> attributes = new HashSet<>();
        attributes.add(AttributeBuilder.build(Name.NAME, name));
        //attributes.add(AttributeBuilder.build(UserGroupSchema.ORG_ID, ORG_ID));

        Uid uid = facade.create(UserGroupOperations.OBJECT_CLASS, attributes, null);

        AssertJUnit.assertNotNull(uid);

        facade.delete(UserGroupOperations.OBJECT_CLASS, uid, null);
    }

    @Test(groups = "UserCreateOpTest", priority = 2, expectedExceptions = InvalidAttributeValueException.class)
    public void testShouldNotCreateUserGroupWithoutName() {
        ConnectorFacade facade = getTestConnection();

        Set<Attribute> attributes = new HashSet<>();
        attributes.add(AttributeBuilder.build(UserGroupSchema.ORG_ID, ORG_ID));

        facade.create(UserGroupOperations.OBJECT_CLASS, attributes, null);

    }
}
