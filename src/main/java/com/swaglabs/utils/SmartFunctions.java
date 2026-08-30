package com.swaglabs.utils;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class SmartFunctions{
	private ReadLocator read;
	private WebDriver driver;
	public SmartFunctions(String pagename,WebDriver driver)
	{
		 read = new ReadLocator(pagename);
		 this.driver=driver;
		 
	}
	
	private By getLocatorValue(String elementname)
	{
		String locatorvalue=read.getLocator(elementname);
		String values[]=locatorvalue.split(":",2);
		By locator=null;
		switch(values[0])
		{
		case "id": locator=By.id(values[1]);
			break;
		case "name": locator=By.name(values[1]);
		break;
		case "classname": locator=By.className(values[1]);
		break;
		case "css":locator= By.className(values[1]);
		break;
		case "xpath":locator=By.xpath(values[1]);
		break;
		case "linktext": locator=By.linkText(values[1]);
		break;
			
		}
		return locator;
	}
	
	protected WebElement getElement(String elementname)
	{
		By locator=getLocatorValue(elementname);
		return driver.findElement(locator);
	}
	
	protected List<WebElement> getElements(String elementname)
	{
		By locator=getLocatorValue(elementname);
		return driver.findElements(locator);
	}
	
	protected void enterText(String elementname,String data)
	{
		getElement(elementname).sendKeys(data);
	}
	protected void click(String elementname)
	{
		getElement(elementname).click();
	}
	protected String getText(String elementname)
	{
		return getElement(elementname).getText();
	}
	protected boolean isVisible(String elementname)
	{
		try {
		return getElement(elementname).isDisplayed();
		}
		catch(Exception e)
		{
			return false;
		}
	}
}
