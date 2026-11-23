package br.tec.ebz.polygon.connector.jumpserver;

import br.tec.ebz.polygon.connector.jumpserver.operations.UserOperations;
import org.identityconnectors.framework.api.ConnectorFacade;
import org.testng.annotations.Test;

public class UserSearchOpTest extends BaseTestConnection{

    @Test(groups = "SearchUserTest", priority = 1)
    public void shouldListAllUsersTest() throws Exception {
        ConnectorFacade facade = getTestConnection();

        ListResultHandler handler = new ListResultHandler();

        facade.search(UserOperations.OBJECT_CLASS, null, handler, null);

    }
}
