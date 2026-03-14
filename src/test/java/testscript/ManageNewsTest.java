package testscript;

import java.io.IOException;
import org.testng.annotations.Test;

import org.testng.Assert;

import pages.LoginPage;
import pages.ManageNewsPage;
import utilities.ExcelUtility;

public class ManageNewsTest extends Base {
	

@Test
	public void verifyTheUserIsAbleToLoginUsingValidCredentials() throws IOException
	{
//		String username="admin";
//		String password="admin";
		String username=ExcelUtility.getStringData(1, 0, "loginpage");
		String password=ExcelUtility.getStringData(1, 1, "loginpage");
		String newsAdded=ExcelUtility.getStringData(1, 0, "news");
		LoginPage loginpage=new LoginPage(driver);
		loginpage.enterTheUsername(username);
		loginpage.enterThePassword(password);
		loginpage.clickOnSignInMethod();
		
		ManageNewsPage news=new ManageNewsPage(driver);
		news.clickOnMoreInfo();
		news.clickOnButtonNew();
		news.entertheNews(newsAdded);
		news.saveButton();
		boolean alertShow=news.isAlertDisplayed();
		Assert.assertTrue(alertShow);
		
	}


}
