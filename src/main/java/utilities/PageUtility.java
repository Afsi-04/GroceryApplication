package utilities;//utility package is a collection of utilities pacakges

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class PageUtility {
	public WebDriver driver;
	//Dropdown
	
	public static void dropDownVisibleText(WebElement element,String text)
	{
		Select select=new Select(element);
		select.selectByVisibleText(text);
	}
	public void dropDownByIndex(WebElement element, int index)
	{
		Select select=new Select(element);
		select.selectByIndex(index);

	}public void deopDownByValue(WebElement element, String value)
	{
		Select select=new Select(element);
		select.selectByValue(value);
	}
	//Action class
	public void dragAndDrop(WebDriver driver,WebElement drag, WebElement drop)
	{
		Actions action=new Actions(driver);
		action.dragAndDrop(drag, drop);
	
	}
	public void rightClck(WebDriver driver, WebElement right)
	{
		Actions action=new Actions(driver);
		action.contextClick(right);
				
	}
	public void doubleClick(WebDriver driver, WebElement click)
	{
		Actions action=new Actions(driver);
		action.doubleClick(click);
	}
	public void mouseHover(WebDriver driver, WebElement mouse)
	{
		Actions action=new Actions(driver);
		action.moveToElement(mouse);
	}
	public void click(WebDriver driver, WebElement click)
	{
		Actions action=new Actions(driver);
		action.click(click);
	}
	
	//Alert Handling
	
	public void simpleAlert(WebElement alerthandling)
	{
//		alerthandling.click();
		Alert alert=driver.switchTo().alert();
		alert.accept();
	}
	public void confirmationAlertAccept(WebElement alertHandling)
	{
//		alertHandling.click();
		Alert alert=driver.switchTo().alert();
		alert.accept();
	}
	public void confirmationAlertDismiss(WebElement alertHandling)
	{
//		alertHandling.click();
		Alert alert=driver.switchTo().alert();
		alert.dismiss();
	}
	public void promptAlert(WebElement prompt,String text)
	{
		prompt.click();
		Alert alert=driver.switchTo().alert();
		alert.sendKeys(text);
		alert.accept();
	}
	//javascript executor
	public void javaScriptExecutorInput(WebElement enterMessage)
	{
		  JavascriptExecutor js = (JavascriptExecutor) driver;//typecaste
	  	  js.executeScript("arguments[0].value='Value';", enterMessage);
	}
	public void javaScriptExecutorDisplay(WebElement showMessage)
	{
		  JavascriptExecutor js = (JavascriptExecutor) driver;//typecaste
	  	  js.executeScript("arguments[0].click();", showMessage);
	}
	//javascript executors,alerthandling, dropdown,actionclass
	//for action class webdriver driver,
}
