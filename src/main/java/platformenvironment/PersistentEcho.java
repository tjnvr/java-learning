package platformenvironment;

import lombok.val;

import java.io.*;
import java.util.Properties;

public class PersistentEcho {
    private final static String PERSISTENT_PROPERTY_NAME = "persistent.property.name";
    private final static String PERSISTENT_PROPERTY_FILE = "PersistentEcho.txt";
    private final static String PERSISTENT_PROPERTY_ENVIRONMENT_NAME = "PERSISTENTECHO";

    public static void main(String[] args) throws IOException {
        val echoEnvValue = System.getenv(PERSISTENT_PROPERTY_ENVIRONMENT_NAME);
        if ((args.length == 0) && echoEnvValue == null) {
            try {
                val value = readFromPropertiesFile();
                if (!value.isEmpty()) {
                    System.out.format("%s from %s: %s%n", PERSISTENT_PROPERTY_NAME, PERSISTENT_PROPERTY_FILE, value);
                }
            } catch (FileNotFoundException e) {
                System.out.format("Nothing in ars, %s or %s%n", PERSISTENT_PROPERTY_ENVIRONMENT_NAME, PERSISTENT_PROPERTY_FILE);
            }
        }

        if (args.length > 0) {
            saveToPropertiesFile(String.join(" ", args));
            return;

        }

        if (echoEnvValue != null) {
            saveToPropertiesFile(String.join(" ", args));
        }
    }

    private static String readFromPropertiesFile() throws IOException {
        val fileInputStream = new FileInputStream(PERSISTENT_PROPERTY_FILE);
        val appProperties = new Properties();
        appProperties.load(fileInputStream);
        fileInputStream.close();
        return appProperties.getProperty(PERSISTENT_PROPERTY_NAME);
    }

    private static void saveToPropertiesFile(String value) throws IOException {
        val appProperties = new Properties();
        appProperties.setProperty(PERSISTENT_PROPERTY_NAME, value);
        val fileOutputStream = new FileOutputStream(PERSISTENT_PROPERTY_FILE);
        appProperties.store(fileOutputStream, "persistent property");
        fileOutputStream.close();
    }
}