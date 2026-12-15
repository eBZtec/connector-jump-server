package br.tec.ebz.polygon.connector.jumpserver;

import br.tec.ebz.polygon.connector.jumpserver.utils.PropertiesReader;
import org.identityconnectors.common.security.GuardedString;
import org.identityconnectors.framework.api.APIConfiguration;
import org.identityconnectors.framework.api.ConnectorFacade;
import org.identityconnectors.framework.api.ConnectorFacadeFactory;
import org.identityconnectors.test.common.TestHelpers;

public class BaseTestConnection {

    private final PropertiesReader propertiesReader;

    public BaseTestConnection() {
        propertiesReader = new PropertiesReader();
    }

    public ConnectorFacade getTestConnection(JumpServerConfiguration configuration) {
        ConnectorFacadeFactory factory = ConnectorFacadeFactory.getInstance();

        APIConfiguration impl = TestHelpers.createTestConfiguration(JumpServerConnector.class, configuration);

        impl.getResultsHandlerConfiguration().setEnableAttributesToGetSearchResultsHandler(false);
        impl.getResultsHandlerConfiguration().setEnableCaseInsensitiveFilter(false);
        impl.getResultsHandlerConfiguration().setEnableFilteredResultsHandler(false);
        impl.getResultsHandlerConfiguration().setEnableNormalizingResultsHandler(false);
        impl.getResultsHandlerConfiguration().setFilteredResultsHandlerInValidationMode(false);

        return factory.newInstance(impl);
    }

    public ConnectorFacade getTestConnection() {
        JumpServerConfiguration configuration = new JumpServerConfiguration();
        configuration.setBaseUrl(propertiesReader.getValue("BASE_URL"));
        configuration.setUsername(propertiesReader.getValue("USERNAME"));
        configuration.setPassword(new GuardedString(propertiesReader.getValue("PASSWORD").toCharArray()));
        configuration.setIsTrustAllCertificates(propertiesReader.getBooleanValue(
                "TRUST_ALL_CERTIFICATES", Boolean.TRUE)
        );
        configuration.setDisableCNCheck(propertiesReader.getBooleanValue(
                "DISABLE_CN_CHECK", Boolean.TRUE));
        configuration.setLimit(Integer.parseInt(propertiesReader.getValue("PAGE_LIMIT")));

        return getTestConnection(configuration);
    }
}
