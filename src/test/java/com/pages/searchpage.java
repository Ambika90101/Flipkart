package com.pages;



import java.util.List;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.Baseclass.DriverFactory;
import com.Baseclass.Library;
import com.Reusabilityfunctions.seleniumreusable;

public class searchpage {
	private WebDriver driver;

	private seleniumreusable se;
	public searchpage(WebDriver driver) {
		this.driver=DriverFactory.getdDriver();
		PageFactory.initElements(driver, this);
		}
	@FindBy(xpath="//input[@name='q']") private WebElement Searchtext;
	@FindBy(xpath="//html[@lang='en-IN']") private WebElement Homepage;
	@FindBy(xpath="//html[@lang='en']")private WebElement searchresult;
	@FindBy(xpath="//div[@class='col col-7-12']")private List<WebElement> EntireResult;
	@FindBy(xpath="(//div[@class='col col-7-12'])[3]")private WebElement FurtherResult;
	
public void Search(String Text) {
	se=new seleniumreusable(driver);
	se.enterValue(Searchtext, Text);
	
	}
public void clicksearch() {
	Searchtext.sendKeys(Keys.ENTER);
	}

public void homescreen() {
	System.out.println(Homepage.isDisplayed());
}
public void Result() {
	System.out.println(searchresult.isDisplayed());
	System.out.println(driver.getTitle());
}

public void printEntireResult() {
	se.MultipleGettext(EntireResult);
}
public void print3rdResult() {
	se.Getvalue(FurtherResult);
}	
}


