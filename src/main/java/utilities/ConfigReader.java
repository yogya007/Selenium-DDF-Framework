package utilities;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader 
{
	static Properties prop;

    public static void loadProperties(String env) {
        try {
        	FileInputStream fis = new FileInputStream(
        	        System.getProperty("user.dir") + "/test-data/config-" + env + ".properties");
            prop = new Properties();
            prop.load(fis);
        } catch (IOException e) {
            throw new RuntimeException("Failed to load config file");
        }
    }

    public static String get(String key) {
        return prop.getProperty(key);
    }
	
	
	
	
	
	
	
	
	

}
