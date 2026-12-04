/*
 * Copyright (c) 2010-2014 Evolveum
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package br.tec.ebz.polygon.connector.jumpserver;

import br.tec.ebz.polygon.connector.jumpserver.api.connection.APIConnection;
import br.tec.ebz.polygon.connector.jumpserver.api.services.GroupsService;
import br.tec.ebz.polygon.connector.jumpserver.api.services.OrgsService;
import br.tec.ebz.polygon.connector.jumpserver.api.services.UsersService;
import org.identityconnectors.common.logging.Log;

public class JumpServerConnection extends APIConnection {

    private static final Log LOG = Log.getLog(JumpServerConnection.class);

    private static final Class<UsersService> USERS_SERVICE_CLASS = UsersService.class;
    private static final Class<GroupsService> GROUPS_SERVICE_CLASS = GroupsService.class;
    private static final Class<OrgsService> ORGS_SERVICE_CLASS = OrgsService.class;

    private UsersService usersService;
    private GroupsService groupsService;
    private OrgsService orgsService;

    public JumpServerConnection(JumpServerConfiguration configuration) {
        super(configuration);
    }

    public void init() {
        fetchToken();
        setupServices();
    }

    private void setupServices() {
        LOG.info("Initializing Jump Server services...");

        usersService = setupClient(USERS_SERVICE_CLASS);
        groupsService = setupClient(GROUPS_SERVICE_CLASS);
        orgsService = setupClient(ORGS_SERVICE_CLASS);

        LOG.ok("Jump Server services initialized.");
    }

    public UsersService getUsersService() {
        return usersService;
    }

    public GroupsService getGroupsService() {
        return groupsService;
    }

    public OrgsService getOrgsService() {
        return orgsService;
    }

    public void dispose() {
        usersService = null;
        groupsService = null;
        LOG.ok("Connector disposed successfully");
    }
}