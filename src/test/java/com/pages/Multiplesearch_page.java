package com.pages;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.Baseclass.DriverFactory;
import com.Baseclass.Library;
import com.Reusabilityfunctions.seleniumreusable;

public class Multiplesearch_page   {
	private WebDriver driver;

	private seleniumreusable se;
	
	public Multiplesearch_page(WebDriver driver) {
		this.driver=DriverFactory.getdDriver();
		PageFactory.initElements( driver, this);
	}
	@FindBy(xpath="//input[@class='lNPl8b']")private WebElement Searchfield;
	
	public void Entersearch(String text) {
		se=new seleniumreusable(driver);
		se.enterValue(Searchfield, text);
		
	}
	public void clicksearch() {
		Searchfield.sendKeys(Keys.ENTER);
	}
	
	
	
	
}
