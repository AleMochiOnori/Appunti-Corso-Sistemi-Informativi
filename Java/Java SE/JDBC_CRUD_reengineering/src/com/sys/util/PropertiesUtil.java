package com.sys.util;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class PropertiesUtil {
	
	public Properties getProperties(String fileName) {
		Properties prop  = new Properties();
		FileInputStream input = null;
		try {
			 input = new FileInputStream(fileName);
			 prop.load(input);
		}
		catch(IOException ex){
			ex.printStackTrace();
		}
		
		return prop;
	}
}
