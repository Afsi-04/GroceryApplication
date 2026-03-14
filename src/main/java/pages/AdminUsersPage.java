package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utilities.PageUtility;

public class AdminUsersPage {
	public WebDriver driver;
	
	@FindBy(xpath="//a[contains(@href,'list-admin' ) and @class='small-box-footer']") WebElement moreInfo;
	@FindBy(xpath="//a[@onclick='click_button(1)']") WebElement newButton;
	@FindBy(xpath="//input[@id='username']") WebElement adminUsername;
	@FindBy(xpath="//input[@name='password']") WebElement adminPassword;
	@FindBy(xpath="//select[@id='user_type']") WebElement selectUser;
	@FindBy(xpath="//button[@name='Create']") WebElement buttonSave;

	
	public AdminUsersPage(WebDriver driver) {
		this.driver=driver;//both variable have same name , local and global
		PageFactory.initElements(driver, this);//initialize webelements
	}
	public void clickOnAdminUsersMoreInfo()
	{
		moreInfo.click();
	}
	public void clickOnNew()
	{
		newButton.click();
	}
	public void enterAdminUserName(String adminusername)
	{
		adminUsername.sendKeys(adminusername);
	}
	public void enterAdminPassword(String adminpassword)
	{
		adminPassword.sendKeys(adminpassword);
	}
	public void selectUsertype(String userType)
	{
		PageUtility.dropDownVisibleText(selectUser,userType);
	}
	public void saveButton()
	{
	    	buttonSave.click();
    }
}
