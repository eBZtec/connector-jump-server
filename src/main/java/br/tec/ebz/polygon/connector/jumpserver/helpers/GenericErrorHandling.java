package br.tec.ebz.polygon.connector.jumpserver.helpers;

import jakarta.ws.rs.BadRequestException;
import jakarta.ws.rs.NotAuthorizedException;
import jakarta.ws.rs.NotFoundException;
import jakarta.ws.rs.ProcessingException;
import org.apache.cxf.interceptor.Fault;
import org.identityconnectors.framework.common.exceptions.*;

import java.io.IOException;
import java.net.NoRouteToHostException;
import java.net.SocketTimeoutException;
import java.nio.channels.UnresolvedAddressException;

public abstract class GenericErrorHandling {
    public static void handler(Exception e, String message) {
        if (e instanceof UnsupportedOperationException) {
            throw new UnsupportedOperationException(message);
        }

        if (e instanceof Fault || e instanceof ProcessingException) {
            throw new ConnectionFailedException(message + ", reason: " + e.getMessage(), e);
        }

        if (e instanceof UnknownUidException || e instanceof NotFoundException) {
            throw new UnknownUidException(e.getMessage() + ", " + message);
        }

        if (e instanceof BadRequestException ex) {
            throw new InvalidAttributeValueException(message + ". Status code response: " + ex.getResponse().getStatus() + ", response: " + ex.getMessage());
        }

        if (e instanceof IOException) {
            if ((e instanceof SocketTimeoutException || e instanceof NoRouteToHostException)) {
                throw new OperationTimeoutException(message + ", timeout occurred, reason: " + e.getMessage(), e);
            }

            throw new ConnectorIOException(message + " IO exception occurred, reason: " + e.getMessage(), e);
        }

        if (e instanceof NotAuthorizedException ex) {
            throw new InvalidCredentialException(message + ". Cause: " + ex.getMessage());
        }

        if (e instanceof ConnectionFailedException || e instanceof UnresolvedAddressException) {
            throw new ConnectionFailedException(message + ". Cause: " + e.getMessage());
        }

        throw new ConnectorException(message + ", reason: " + e.getMessage());

    }
}
