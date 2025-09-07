package utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {
	private static Properties properties = new Properties();
	
	static {
		try {
			FileInputStream fis = new FileInputStream("src/test/resources/config.properties");
			properties.load(fis);
		}catch(IOException e) {
			System.out.println("Failed to load config.properties file");
		}
	}
	
	//Method to get property value by key
	public static String getProperty(String key) {
		return properties.getProperty(key);
	}

}
