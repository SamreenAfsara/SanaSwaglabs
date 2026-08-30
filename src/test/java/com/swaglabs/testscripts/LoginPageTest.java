package com.swaglabs.testscripts;

import java.util.List;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.swaglabs.pages.Inventorypage;
import com.swaglabs.pages.Loginpage;
import com.swaglabs.utils.Browser;
import com.swaglabs.utils.DataConfig;
import com.swaglabs.utils.ReadData;

public class LoginPageTest  extends Browser{
	Loginpage loginpage;
	Inventorypage inventorypage;
	 ReadData read;
	 
	
	@Parameters({"browser"})
	@BeforeMethod(alwaysRun=true)
	public void setup(@Optional("chrome") String browsername)
	{
		launchBrowser(browsername);
		openURL();
		 loginpage = new Loginpage("loginpage",driver);
		read= new ReadData("loginpage");
		 inventorypage = new Inventorypage("inventorypage",driver);

	}

	
	@AfterMethod(alwaysRun=true)
	public void teardown()
	{
		close();
	}
	
	@Test(groups="smoke")
	public void verifyLoginBtnFunctionalityWithBlankUsernameAndBlankPassword()
	{
	
		loginpage.clickLoginBtn();
		String actualErrormsg=loginpage.getErrorMsg();
		Assert.assertEquals(actualErrormsg, DataConfig.BLANK_ERRORMSG);
		
	}
	
	@Test(groups="sanity")
	public void verifyLoginBtnFunctionalityWithBlankPassword() throws InterruptedException
	{
	
		String uname=read.getData(2, 0);
		loginpage.enterUsername(uname);
		Thread.sleep(5000);
		loginpage.clickLoginBtn();
		String actualErrormsg=loginpage.getErrorMsg();
		Assert.assertEquals(actualErrormsg, DataConfig.BLANK_PASSWORD_ERRORMSG);
		
	}
	@Test(groups="sanity",description="")
	public void verifyLoginBtnFunctionalityInvalidUsernameAndInvalidPassword() throws InterruptedException
	{
	
		List<String> logindata=read.getData(9);
		String username=logindata.get(0);
		String password=logindata.get(1);

		loginpage.enterUsername(username);
		Thread.sleep(5000);
		loginpage.enterPassword(password);
		Thread.sleep(5000);
		loginpage.clickLoginBtn();
		String actualErrormsg=loginpage.getErrorMsg();
		Assert.assertEquals(actualErrormsg, DataConfig.INVALID_ERRORMSG);
		
	}
	@Test(enabled=false,description="")
	public void verifyLoginBtnFunctionalityValidUsernameAndValidPassword() throws InterruptedException
	{
	
		List<String> logindata=read.getData(1);
		String username=logindata.get(0);
		String password=logindata.get(1);

		loginpage.enterUsername(username);
		Thread.sleep(5000);
		loginpage.enterPassword(password);
		Thread.sleep(5000);
		loginpage.clickLoginBtn();
	 
		Assert.assertTrue( inventorypage.isProductTitleVisible());
		
	}
	
	@Test(enabled=true,dataProvider="testdata",groups="smoke")
	public void verifyLoginBtnFunctionalityValidUsernameAndValidPassword(String username,String password) throws InterruptedException
	{
	
		
		loginpage.enterUsername(username);
		Thread.sleep(5000);
		loginpage.enterPassword(password);
		Thread.sleep(5000);
		loginpage.clickLoginBtn();
	 
		Assert.assertTrue( inventorypage.isProductTitleVisible());
		
	}
	
	@DataProvider(name="testdata")
	public Object[][] logindata()
	{
		ReadData read= new ReadData("loginpage");
		return read.getData();
		
	}
	
	
	
}
