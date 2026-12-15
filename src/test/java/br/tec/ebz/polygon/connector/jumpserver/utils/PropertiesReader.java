package br.tec.ebz.polygon.connector.jumpserver.utils;

import org.identityconnectors.common.logging.Log;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class PropertiesReader {
    private static final Log LOG = Log.getLog(PropertiesReader.class);
    private static final Properties prop = new Properties();
    private static final String PROPERTIES_FILE = "/test.properties";

    public PropertiesReader() {
        try {
            prop.load(getClass().getResourceAsStream(PROPERTIES_FILE));
        } catch (FileNotFoundException e) {
            LOG.error(e, "File not found: {0}", e.getLocalizedMessage());
        } catch (IOException e) {
            LOG.error(e, "IO exception occurred {0}", e.getLocalizedMessage());
        } catch (NullPointerException e) {
            LOG.error(e, "Properties file not found", e.getLocalizedMessage());
        }
    }

    public String getValue(String property) {
        return prop.getProperty(property);
    }

    public Boolean getBooleanValue(String property, Boolean defaultValue) {
        String value = prop.getProperty(property);

        if (value == null) return defaultValue;

        return value.equalsIgnoreCase("true") ? Boolean.TRUE : Boolean.FALSE;
    }

}
