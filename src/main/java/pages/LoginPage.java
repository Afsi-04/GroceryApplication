package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utilities.PageUtility;

//with pagefactory -@findby(this is more efficient)
//without page factory- without @findby

public class LoginPage {
	public WebDriver driver;
	@FindBy(xpath="//input[@placeholder='Username']")WebElement usernName;
	@FindBy(xpath="//input[@placeholder='Password']")WebElement passWord;
	@FindBy(xpath="//button[@type='submit']")WebElement button;
	@FindBy(xpath="//p[text()='Dashboard']")WebElement dashboard;
	@FindBy(xpath="//div[contains(@class,'alert-dismissible')]") WebElement alert;
//	@FindBy(xpath="//div[contains(@class,'alert-dismissible')]") WebElement drop;
	
	
	public LoginPage(WebDriver driver) {
		this.driver=driver;//both variable have same name , local and global
		PageFactory.initElements(driver, this);//initialize webelements
	}
	public void enterTheUsername(String username)
	{
		usernName.sendKeys(username);
	}
	public void enterThePassword(String password2)
	{
		passWord.sendKeys(password2);
	}
	public void clickOnSignInMethod()
	{
		button.click();
	}
	public boolean isDashboardDisplayed()
	{
		return dashboard.isDisplayed();//return true o false
	}
	public boolean isAlertDisplayed()
	{
		return alert.isDisplayed();
	}
//	public void dropDown()
//	{
//		PageUtility utility=new PageUtility();
//		utility.dropDownVisibleText(drop, "text");
//		
//	}
	
}
