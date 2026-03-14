package testscript;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import pages.LoginPage;
import utilities.ExcelUtility;

public class LoginTest extends Base{
//	testNG-test execution and assertion
//	2 types of assertion, hard and soft
	//hard-if assertion fail, the execution stop and assertion error throws
	//soft assertion- if assertion fails, the test execution continuous, it will show , if we dont call assertall method it will show as test will always pass
	//hard use asserton class, classname.methodname to call method
	//soft softassert class, create object then invoke methods
	
	@Test
	public void verifyTheUserIsAbleToLoginUsingValidCredentials() throws IOException
	{
//		String username="admin";
//		String password="admin";
		String username=ExcelUtility.getStringData(1, 0, "loginpage");
		String password=ExcelUtility.getStringData(1, 1, "loginpage");
		LoginPage loginpage=new LoginPage(driver);
		loginpage.enterTheUsername(username);
		loginpage.enterThePassword(password);
		loginpage.clickOnSignInMethod();
		boolean homepage=loginpage.isDashboardDisplayed();
		Assert.assertTrue(homepage);
		
	}
	@Test
	
	public void verifyTheUserIsAbleToLoginUsingValidUsernameAndInvalidPassword() throws IOException
	{
//		String username="admin";
//		String password="adminnnn";
		String username=ExcelUtility.getStringData(2, 0, "loginpage");
		String password=ExcelUtility.getStringData(2, 1, "loginpage");
		LoginPage loginpage=new LoginPage(driver);
		loginpage.enterTheUsername(username);
		loginpage.enterThePassword(password);
		loginpage.clickOnSignInMethod();
		boolean homepage=loginpage.isAlertDisplayed();//check if the alert box comes
		Assert.assertTrue(homepage);
		
		
		
	}
	@Test
	public void verifyTheUserIsAbleToLoginUsingInvalidUsernameAndInvalidPassword() throws IOException
	{
//		String username="adminmnm";
//		String password="adminnnn";
		String username=ExcelUtility.getStringData(3, 0, "loginpage");
		String password=ExcelUtility.getStringData(3, 1, "loginpage");
		LoginPage loginpage=new LoginPage(driver);
		loginpage.enterTheUsername(username);
		loginpage.enterThePassword(password);
		loginpage.clickOnSignInMethod();
		boolean homepage=loginpage.isAlertDisplayed();
		Assert.assertTrue(homepage);
		
		
		
	}
	@Test
	public void verifyTheUserIsAbleToLoginUsingInvalidUsernameAndValidPassword() throws IOException
	{
//		String username="adminmnm";//without excel
//		String password="admin";//withput excel
		String username=ExcelUtility.getStringData(4, 0, "loginpage");
		String password=ExcelUtility.getStringData(4, 1, "loginpage");
		LoginPage loginpage=new LoginPage(driver);
		loginpage.enterTheUsername(username);
		loginpage.enterThePassword(password);
		loginpage.clickOnSignInMethod();
		boolean homepage=loginpage.isAlertDisplayed();
		Assert.assertTrue(homepage);
		
		
		
	}
	

}
