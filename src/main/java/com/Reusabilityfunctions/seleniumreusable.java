package com.Reusabilityfunctions;



import java.io.File;
import java.time.Duration;
import java.util.List;
import java.util.Set;


import org.apache.commons.io.FileUtils;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.Baseclass.Library;

import io.cucumber.java.Scenario;

public class seleniumreusable  extends Library{
	private WebDriver driver;
	private Actions act;
	public seleniumreusable() {
		this.driver=com.Baseclass.DriverFactory.getdDriver();
	}
	 
	public seleniumreusable(WebDriver driver) {
		this.driver=driver;
	}
	
	public void enterValue(WebElement element, String text) {
		try {
			element.sendKeys(text);
			Logger.info("***************enter value*******************");
			
			
		}
		catch (Exception e)
		{
		System.out.println("no such element found");	
		}
	}
	
	public void click(WebElement element) {
		try {
			element.click();
			Logger.info("***************clicked button*******************");
			
		}
		catch (Exception e)
		{
		System.out.println("no such element found");	
		}
	}
	
	public void getTitle() {
		try {
			System.out.println(driver.getTitle());
			
		}
		catch (Exception e)
		{
		System.out.println("Could not get the Title");	
		}
	}
	public void screenshot(String path) {
		TakesScreenshot ts = (TakesScreenshot) driver;
		File source = ts.getScreenshotAs(OutputType.FILE);
		try {
			FileUtils.copyFile(source,new File(path));
		}
		catch(Exception e) {
			System.out.println("Screenshot not found");
		}
	}
	public void MultipleGettext(List<WebElement> element) {
		List<WebElement> text = element;
		System.out.println(text.size());
		
		for(WebElement textcount:text) {
			String totallist = textcount.getText();
			System.out.println("****************************");
			System.out.println(totallist);
			}
		}
	public void Getvalue(WebElement element) {
		String Text = element.getText();
		System.out.println(Text);
	}
	 public void dropdown(WebElement element, String text) {
		 Select drp = new Select(element);
		 drp.selectByValue(text);
	 }
	 public void scrolldown(WebElement element) {
		 JavascriptExecutor js = (JavascriptExecutor) driver;
		 js.executeScript("arguments[0].click();", element);
	 } 
	 
	 public void waits() throws Throwable {
		 Thread.sleep(2000);
	 }
	  public void mouseover(WebElement element) {
		act=new Actions(driver);
		act.moveToElement(element).perform();
		  
	  }
	  public void moveelement(WebElement element) {
		  act=new Actions(driver);
		  act.moveToElement(element).click().perform();
	  }
	 public void windowhandling(WebElement element) {
		 String parentwindow = driver.getWindowHandle();
		 //element.click();
		 System.out.println(parentwindow);
		 
		 Set<String> allwindow = driver.getWindowHandles();
		 
		 System.out.println(allwindow.size());
		 for(String childwindow:allwindow) {
			 driver.switchTo().window(childwindow);
			 System.out.println(childwindow);
		 }
		 }
	public void attachscreenshot(Scenario cucumberscenario) {
		final byte[] screenshot=((TakesScreenshot)driver).getScreenshotAs(OutputType.BYTES);
		
		cucumberscenario.attach(screenshot, "image/png", "flipkartAutomation");
		}
	public void closeapp() {
		driver.quit();
		System.out.println("Browser closed");
	}
	public void wautForVisisbility(WebElement element) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(element));
	}
	public void highleterelement(WebElement element) {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].style.background='yellow'", element);
	}
	public void navigateback() {
		driver.navigate().back();
	}
}
