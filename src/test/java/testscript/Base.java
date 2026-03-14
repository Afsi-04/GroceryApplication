package testscript;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class Base {
	public WebDriver driver;
	@BeforeMethod
	public void browserInitialization()
	{
		driver=new ChromeDriver();//open the chrome
		driver.get("https://groceryapp.uniqassosiates.com/admin");//opens the given url
		driver.manage().window().maximize();//maximize the chrome window
//		driver.close();//close the current browser window
//		driver.quit();//close all browser window
		
	}
	
//	@AfterMethod
	
//	public void browserQuit()
//	{
//		driver.quit();
//	}
	
	
}
