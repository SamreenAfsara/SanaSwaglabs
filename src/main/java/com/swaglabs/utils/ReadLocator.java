package com.swaglabs.utils;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.Properties;

public class ReadLocator {
	private Properties pro;
	
	public ReadLocator(String pagename)
	{
		String filename="src/test/resources/resources/locators/"+pagename+".properties";
		try {
			FileInputStream instream = new FileInputStream(filename);
			 pro=new Properties();
			pro.load(instream);
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public String getLocator(String elementname)
	{
		return pro.getProperty(elementname);
	}

	
	public static void main(String[] args) {
		ReadLocator read = new ReadLocator("loginpage");
		System.out.println(read.getLocator("username"));
	}
}
//Swaglabs/src/test/resources/resources/locators/inventorypage.properties
