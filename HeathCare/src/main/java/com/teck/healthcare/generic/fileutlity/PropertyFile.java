package com.teck.healthcare.generic.fileutlity;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class PropertyFile {

	
	public String getDataFromPropertyFile(String Key) throws IOException {
		FileInputStream fis=new FileInputStream("./CommonData/Commondata.properties");
		
		Properties p= new Properties();
		p.load(fis);
		String value=p.getProperty(Key);
		
		return value;
		
	}
	
}
