package com.swaglabs.pages;

import org.openqa.selenium.WebDriver;

import com.swaglabs.utils.SmartFunctions;

public class Loginpage extends SmartFunctions{

	public Loginpage(String pagename, WebDriver driver) {
		super(pagename, driver);
	}
	
	public void enterUsername(String username)
	{
		enterText("username", username);
	}
	
	public void enterPassword(String password)
	{
		enterText("password", password);
	}
	
	public void clickLoginBtn()
	{
		click("loginbtn");
	}
	
	public String getErrorMsg()
	{
		return getText("errormsg");
	}
	

}
