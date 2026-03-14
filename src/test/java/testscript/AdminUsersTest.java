package testscript;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import pages.AdminUsersPage;
import pages.LoginPage;
import utilities.ExcelUtility;

public class AdminUsersTest extends Base{
	@Test
	public void verifyTheUserIsAbleToLoginUsingValidCredentials() throws IOException
	{
		String username=ExcelUtility.getStringData(1, 0, "loginpage");
		String password=ExcelUtility.getStringData(1, 1, "loginpage");
		String adminusername=ExcelUtility.getStringData(1, 0, "adminusers");
		String adminpassword=ExcelUtility.getStringData(1, 1, "loginpage");
		LoginPage loginpage=new LoginPage(driver);
		loginpage.enterTheUsername(username);
		loginpage.enterThePassword(password);
		loginpage.clickOnSignInMethod();
		AdminUsersPage adminuser=new AdminUsersPage(driver);
		
		adminuser.clickOnAdminUsersMoreInfo();
		adminuser.clickOnNew();
		adminuser.enterAdminUserName(adminusername);
		adminuser.enterAdminPassword(adminpassword);
		String userType="Admin";
		adminuser.selectUsertype(userType);
		adminuser.saveButton();
		boolean homepage=loginpage.isDashboardDisplayed();
		Assert.assertTrue(homepage);
		
	}

}
