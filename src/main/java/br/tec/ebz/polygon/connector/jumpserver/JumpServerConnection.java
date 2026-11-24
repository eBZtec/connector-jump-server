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
import br.tec.ebz.polygon.connector.jumpserver.api.services.UsersService;
import org.identityconnectors.common.logging.Log;

import java.net.MalformedURLException;

public class JumpServerConnection extends APIConnection {

    private static final Log LOG = Log.getLog(JumpServerConnection.class);

    private static final Class<UsersService> USERS_SERVICE_CLASS = UsersService.class;

    private UsersService usersService;

    public JumpServerConnection(JumpServerConfiguration configuration) throws MalformedURLException {
        super(configuration);
    }

    public void init() {
        fetchToken();
    }

    public void setupServices() {
        LOG.info("Initializing Jump Server services...");

        usersService = setupClient(UsersService.class);

        LOG.ok("Jump Server services initialized.");
    }

    public UsersService getUsersService() {
        return usersService;
    }

    public void dispose() {
        LOG.ok("Connector disposed successfully");
    }
}