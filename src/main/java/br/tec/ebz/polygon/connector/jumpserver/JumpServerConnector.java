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

import br.tec.ebz.polygon.connector.jumpserver.helpers.GenericErrorHandling;
import br.tec.ebz.polygon.connector.jumpserver.operations.OrgOperations;
import br.tec.ebz.polygon.connector.jumpserver.operations.UserGroupOperations;
import br.tec.ebz.polygon.connector.jumpserver.operations.UserOperations;
import org.identityconnectors.common.CollectionUtil;
import org.identityconnectors.common.logging.Log;
import org.identityconnectors.framework.common.exceptions.ConnectionFailedException;
import org.identityconnectors.framework.common.exceptions.ConnectorException;
import org.identityconnectors.framework.common.objects.*;
import org.identityconnectors.framework.common.objects.filter.Filter;
import org.identityconnectors.framework.common.objects.filter.FilterTranslator;
import org.identityconnectors.framework.spi.Configuration;
import org.identityconnectors.framework.spi.ConnectorClass;
import org.identityconnectors.framework.spi.PoolableConnector;
import org.identityconnectors.framework.spi.operations.*;

import java.util.Set;


@ConnectorClass(displayNameKey = "jumpserver.connector.display", configurationClass = JumpServerConfiguration.class)
public class JumpServerConnector implements
        PoolableConnector, TestOp, SearchOp<Filter>, DeleteOp, CreateOp, UpdateDeltaOp, SchemaOp {

    private static final Log LOG = Log.getLog(JumpServerConnector.class);

    private JumpServerConfiguration configuration;
    private JumpServerConnection connection;

    private UserOperations userOperations;
    private UserGroupOperations userGroupOperations;
    private OrgOperations orgOperations;

    @Override
    public Configuration getConfiguration() {
        return configuration;
    }

    @Override
    public void init(Configuration configuration) {
        this.configuration = (JumpServerConfiguration)configuration;
        configuration.validate();

        try {
            connection = new JumpServerConnection(this.configuration);
            connection.init();

            userOperations = new UserOperations(
                    connection.getUsersService(),
                    connection.getJsonMapper(),
                    this.configuration
            );

            userGroupOperations = new UserGroupOperations(
                    connection.getGroupsService(),
                    this.configuration,
                    connection.getJsonMapper()
            );

            orgOperations = new OrgOperations(
                    this.configuration,
                    connection.getOrgsService()
            );

        }  catch (Exception e) {
            GenericErrorHandling.handler(e, "Could not connect to Jump Server, reason: " + e.getMessage());
        }
    }

    @Override
    public void dispose() {
        configuration = null;
        if (connection != null) {
            connection.dispose();
            connection = null;
        }
    }

    @Override
    public void test() {
        if (!connection.isValidToken()) {
            throw new ConnectionFailedException("Token is not valid");
        }
        LOG.ok("Test connection executed successfully.");
    }

    @Override
    public void checkAlive() {
        LOG.info("Starting method \"checkAlive\". Verifying if the token still valid....");
        if (!connection.isValidToken()) {
            throw new ConnectorException("Token is not valid.");
        }
        LOG.ok("Finishing method \"checkAlive\". Token is valid.");
    }

    @Override
    public FilterTranslator<Filter> createFilterTranslator(ObjectClass objectClass, OperationOptions operationOptions) {
        return CollectionUtil::newList;
    }

    @Override
    public void executeQuery(ObjectClass objectClass, Filter filter, ResultsHandler resultsHandler, OperationOptions operationOptions) {
        try {
            if (objectClass.is(UserOperations.OBJECT_CLASS_NAME)) {
                userOperations.search(filter, resultsHandler);
            } else if (objectClass.is(UserGroupOperations.OBJECT_CLASS_NAME)) {
                userGroupOperations.search(filter, resultsHandler);
            } else if (objectClass.is(OrgOperations.OBJECT_CLASS_NAME)) {
                orgOperations.search(filter, resultsHandler);
            } else {
                throw new UnsupportedOperationException("Object class \"" + objectClass.getObjectClassValue() + "\" is not supported.");
            }
        } catch (Exception e) {
            LOG.error("Could not search object, reason: {0}", e.getMessage());
            GenericErrorHandling.handler(e, "Could not search object, reason: " + e.getMessage());
        }
    }

    @Override
    public void delete(ObjectClass objectClass, Uid uid, OperationOptions operationOptions) {
        try {
            if (objectClass.is(UserOperations.OBJECT_CLASS_NAME)) {
                userOperations.delete(uid);
            } else if (objectClass.is(UserGroupOperations.OBJECT_CLASS_NAME)) {
                userGroupOperations.delete(uid);
            } else if (objectClass.is(OrgOperations.OBJECT_CLASS_NAME)) {
                orgOperations.delete(uid);
            } else {
                throw new UnsupportedOperationException("Object class \"" + objectClass.getObjectClassValue() + "\" is not supported.");
            }
        } catch (Exception e) {
            LOG.error("Could not delete object, reason: {0}", e.getMessage());
            GenericErrorHandling.handler(e, "Could not delete object, reason: " + e.getMessage());
        }
    }

    @Override
    public Uid create(ObjectClass objectClass, Set<Attribute> set, OperationOptions operationOptions) {
        Uid uid = null;
        try {
            if (objectClass.is(UserOperations.OBJECT_CLASS_NAME)) {
                uid = userOperations.create(set);
            } else if (objectClass.is(UserGroupOperations.OBJECT_CLASS_NAME)) {
                uid = userGroupOperations.create(set);
            } else {
                throw new UnsupportedOperationException("Object class \"" + objectClass.getObjectClassValue() + "\" is not supported.");
            }
        } catch (Exception e) {
            LOG.error("Could not create object, reason: {0}", e.getMessage());
            GenericErrorHandling.handler(e, "Could not create object, reason: " + e.getMessage());
        }
        return uid;
    }

    @Override
    public Set<AttributeDelta> updateDelta(ObjectClass objectClass, Uid uid, Set<AttributeDelta> set, OperationOptions operationOptions) {
        try {
            if (objectClass.is(UserOperations.OBJECT_CLASS_NAME)) {
                userOperations.update(uid, set);
            } else if (objectClass.is(UserGroupOperations.OBJECT_CLASS_NAME)) {
                userGroupOperations.update(uid, set);
            } else {
                throw new UnsupportedOperationException("Object class \"" + objectClass.getObjectClassValue() + "\" is not supported.");
            }
        } catch (Exception e) {
            LOG.error("Could not update object, reason: {0}", e.getMessage());
            GenericErrorHandling.handler(e, "Could not update object, reason: " + e.getMessage());
        }
        return Set.of();
    }

    @Override
    public Schema schema() {
        SchemaBuilder schemaBuilder = new SchemaBuilder(JumpServerConnector.class);

        schemaBuilder.defineObjectClass(userOperations.schema());
        schemaBuilder.defineObjectClass(userGroupOperations.schema());
        schemaBuilder.defineObjectClass(orgOperations.schema());

        return schemaBuilder.build();
    }
}
