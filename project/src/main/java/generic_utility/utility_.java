package generic_utility;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class utility_ {
	public String getdataFromPropertiesFile(String key) throws IOException {
		
		FileInputStream fi = new FileInputStream("C:\\Users\\Mukes\\OneDrive\\Desktop\\selenium_new\\project\\src\\test\\resources\\Commondata.properties");
		Properties poij = new Properties();
		poij.load(fi);
		
		String value = poij.getProperty(key);
		
		return value;
		 
		
		
		
	}
	
			
	}


