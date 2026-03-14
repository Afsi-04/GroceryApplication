package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ManageNewsPage {
	public WebDriver driver;
	@FindBy(xpath="//a[contains(@href,'list-news')]")WebElement manageNews;
	@FindBy(xpath="//a[@onclick='click_button(1)']")WebElement buttonNew;
	@FindBy(xpath="//textarea[@name='news']")WebElement news;
	@FindBy(xpath="//button[@type='submit']")WebElement buttonSave;
	@FindBy(xpath="//div[contains(@class,'alert-dismissible')]") WebElement alert;
	
	
	public ManageNewsPage(WebDriver driver) {
		this.driver=driver;//both variable have same name , local and global
		PageFactory.initElements(driver, this);//initialize webelements
	}
	
	public void clickOnMoreInfo()
	{
		manageNews.click();
	}
	public void clickOnButtonNew()
	{
		buttonNew.click();
	}
	public void entertheNews(String newsAdded)
	{
		news.sendKeys(newsAdded);
	}
    public void saveButton()
    {
    	buttonSave.click();
    }
    public boolean isAlertDisplayed()
	{
		return alert.isDisplayed();
	}

}
