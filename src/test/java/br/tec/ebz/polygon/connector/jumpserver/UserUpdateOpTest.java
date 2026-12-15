package br.tec.ebz.polygon.connector.jumpserver;

import br.tec.ebz.polygon.connector.jumpserver.operations.UserOperations;
import br.tec.ebz.polygon.connector.jumpserver.schemas.UserSchema;
import org.identityconnectors.common.security.GuardedString;
import org.identityconnectors.framework.api.ConnectorFacade;
import org.identityconnectors.framework.common.objects.*;
import org.identityconnectors.framework.common.objects.filter.EqualsFilter;
import org.testng.AssertJUnit;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.util.*;

public class UserUpdateOpTest extends BaseTestConnection {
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

    private Uid createRandomUser(ConnectorFacade facade) {
        Set<Attribute> attributes = new HashSet<>();

        String group = "{\"id\": \""+ GROUP_ID +"\"}";
        List<String> groupsToAdd = new ArrayList<>();
        groupsToAdd.add(group);

        attributes.add(AttributeBuilder.build(Name.NAME, username));
        attributes.add(AttributeBuilder.build(UserSchema.NAME, name));
        attributes.add(AttributeBuilder.build(UserSchema.EMAIL, email));
        attributes.add(AttributeBuilder.build(UserSchema.GROUPS, groupsToAdd));
        attributes.add(AttributeBuilder.build(UserSchema.IS_ACTIVE, true));
        attributes.add(AttributeBuilder.build(OperationalAttributes.PASSWORD_NAME, USER_PASSWORD));

        Uid uid = facade.create(UserOperations.OBJECT_CLASS, attributes, null);
        AssertJUnit.assertNotNull(uid);

        return uid;
    }

    private ConnectorObject searchByUid(ConnectorFacade facade, Uid uid) {
        ListResultHandler handler = new ListResultHandler();
        EqualsFilter filter = new EqualsFilter(uid);

        facade.search(UserOperations.OBJECT_CLASS, filter, handler, null);
        List<ConnectorObject> objects = handler.getObjects();
        AssertJUnit.assertEquals(1, objects.size());

        return objects.get(0);
    }

    @Test(groups = "UpdateUserTest", priority = 1)
    public void shouldUpdateNameAttributeTest() {
        final Set<AttributeDelta> deltas = new HashSet<>();
        String updateNameTo = "Updated Name";
        ConnectorFacade facade = getTestConnection();

        AttributeDeltaBuilder builder = new AttributeDeltaBuilder();
        builder.setName(UserSchema.NAME);
        builder.addValueToReplace(updateNameTo);
        deltas.add(builder.build());

        Uid uid = createRandomUser(facade);

        facade.updateDelta(UserOperations.OBJECT_CLASS, uid, deltas, null);

        ConnectorObject userFound = searchByUid(facade, uid);
        String name = userFound.getAttributeByName(UserSchema.NAME).getValue().get(0).toString();

        facade.delete(UserOperations.OBJECT_CLASS, uid, null);

        AssertJUnit.assertEquals(updateNameTo, name);
    }

    @Test(groups = "UpdateUserTest", priority = 1)
    public void shouldAddANewGroupToTheUserTest() {
        final Set<AttributeDelta> deltas = new HashSet<>();
        boolean containsGroup = false;

        String group = "{\"id\": \""+ GROUP_ID +"\"}";
        List<String> groupsToAdd = new ArrayList<>();
        groupsToAdd.add(group);

        ConnectorFacade facade = getTestConnection();

        AttributeDeltaBuilder builder = new AttributeDeltaBuilder();
        builder.setName(UserSchema.GROUPS);
        builder.addValueToAdd(groupsToAdd);
        deltas.add(builder.build());

        Uid uid = createRandomUser(facade);

        facade.updateDelta(UserOperations.OBJECT_CLASS, uid, deltas, null);

        ConnectorObject userFound = searchByUid(facade, uid);
        List<Object> updatedGroups = userFound.getAttributeByName(UserSchema.GROUPS).getValue();

        for (Object groupObject: updatedGroups) {
            String groupAsString = (String) groupObject;

            if (groupAsString.contains(GROUP_ID)) {
                containsGroup = true;
                break;
            }
        }

        facade.delete(UserOperations.OBJECT_CLASS, uid, null);

        AssertJUnit.assertTrue(containsGroup);
    }

    @Test(groups = "UpdateUserTest", priority = 1)
    public void shouldAddANewGroupAndAfterThatRemoveTheSameGroupTest() {
        final Set<AttributeDelta> deltas = new HashSet<>();

        String group = "{\"id\": \""+ GROUP_ID +"\"}";
        List<String> groupsToAdd = new ArrayList<>();
        groupsToAdd.add(group);

        ConnectorFacade facade = getTestConnection();

        AttributeDeltaBuilder builder = new AttributeDeltaBuilder();
        builder.setName(UserSchema.GROUPS);
        builder.addValueToAdd(groupsToAdd);
        deltas.add(builder.build());

        Uid uid = createRandomUser(facade);

        facade.updateDelta(UserOperations.OBJECT_CLASS, uid, deltas, null);

        final Set<AttributeDelta> deltaDelete = new HashSet<>();
        AttributeDeltaBuilder builderDelete = new AttributeDeltaBuilder();
        builderDelete.setName(UserSchema.GROUPS);
        builderDelete.addValueToRemove(groupsToAdd);
        deltaDelete.add(builderDelete.build());

        facade.updateDelta(UserOperations.OBJECT_CLASS, uid, deltaDelete, null);

        ConnectorObject userFound = searchByUid(facade, uid);
        List<Object> updatedGroups = userFound.getAttributeByName(UserSchema.GROUPS).getValue();

        AssertJUnit.assertTrue(updatedGroups.isEmpty());

        facade.delete(UserOperations.OBJECT_CLASS, uid, null);
    }

    @Test(groups = "UpdateUserTest", priority = 4)
    public void shouldAddANewGroupAndAfterThatRemoveTheSameGroupTest2() {
        Boolean containsGroup = false;
        final Set<AttributeDelta> deltas = new HashSet<>();

        String groupToAdd = "{\"id\":\"48343ddd-0c3c-4840-a462-deeb1a9c97d7\",\"name\":\"ldap - admins\"}";
        String groupToRemove = "{\"id\":\"51b0a172-a6f3-4d81-a27e-0368e6dfdf9c\",\"name\":\"midpoint-admins\"}";

        List<String> groupsToAdd = new ArrayList<>();
        groupsToAdd.add(groupToAdd);

        List<String> groupsToRemove = new ArrayList<>();
        groupsToRemove.add(groupToRemove);

        ConnectorFacade facade = getTestConnection();

        AttributeDeltaBuilder builder = new AttributeDeltaBuilder();
        builder.setName(UserSchema.GROUPS);
        builder.addValueToAdd(groupsToAdd);
        builder.addValueToRemove(groupsToRemove);

        deltas.add(builder.build());

        Uid uid = createRandomUser(facade);

        facade.updateDelta(UserOperations.OBJECT_CLASS, uid, deltas, null);

        ConnectorObject userFound = searchByUid(facade, uid);
        List<Object> updatedGroups = userFound.getAttributeByName(UserSchema.GROUPS).getValue();

        AssertJUnit.assertEquals(1, updatedGroups.size());

        for (Object groups: updatedGroups) {
            String groupName = (String) groups;

            if (groupName.contains("ldap - admins")) {
                containsGroup = true;
                break;
            }

        }

        AssertJUnit.assertTrue(containsGroup);

        facade.delete(UserOperations.OBJECT_CLASS, uid, null);
    }
}
