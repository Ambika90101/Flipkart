package com.pages;

import java.io.IOException;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.Baseclass.DriverFactory;
import com.Baseclass.Library;
import com.Reusabilityfunctions.seleniumreusable;
import com.utilities.excelutilities;

public class Searchexcel_page {
	private WebDriver driver;

	private excelutilities excel ;
	private seleniumreusable se;
	public Searchexcel_page(WebDriver driver) {
	this.driver=DriverFactory.getdDriver();
	PageFactory.initElements( driver, this);
	
	}
	@FindBy(xpath="//input[@name='q']")private WebElement Search;
	@FindBy(xpath="//div[@id='container']")private WebElement homepage;
	public void Searchwithexcel() throws Throwable {
		excel = new excelutilities();
		se = new seleniumreusable(driver);
		for(int i=1;i<=6;i++) {
			se = new seleniumreusable(driver);
			se.enterValue(Search, excel.excelread("sheet1", i, 0));
			Search.sendKeys(Keys.ENTER);
			se.waits();
		
			if(homepage.isDisplayed()) {
				excel.excelwrite("sheet1", i, 1, "PASS");
				}else {
					excel.excelwrite("sheet1", i, 1, "FAIL");
				}
			se.navigateback();
		}
	}


}
