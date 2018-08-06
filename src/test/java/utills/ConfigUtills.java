package utills;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/**
 * Contains methods which is required for test configurations are present here
 * Please Note: Only methods required for assignment are placed here
 *
 * @author methunmohan
 */
public class ConfigUtills {

    private static Properties configParams = new Properties();

    /**
     * This method loads the property file which is required in reading its content
     * @param propertyfile
     */
    private static void loadProperties(String propertyfile){
        try {
                InputStream propertiesfiles = new FileInputStream(propertyfile);
                configParams.load(propertiesfiles);
        }
        catch (FileNotFoundException e){
            e.printStackTrace();
        }
        catch (IOException e){
            e.printStackTrace();
        }

    }

    /**
     * This method is used to read the parameter from config files ie .properties file
     * @param key
     * @return
     */
    public static String getProperty(String key){
        loadProperties("environment.properties");
       return configParams.getProperty(key);
    }
}
