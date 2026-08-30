package com.swaglabs.pages;

import org.openqa.selenium.WebDriver;

import com.swaglabs.utils.SmartFunctions;

public class Inventorypage  extends SmartFunctions{

	public Inventorypage(String pagename, WebDriver driver) {
		super(pagename, driver);
		
	}
	
	public boolean isProductTitleVisible()
	{
		return isVisible("producttitle");
	}
	

}
