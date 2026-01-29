package com.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.Baseclass.DriverFactory;
import com.Baseclass.Library;
import com.Reusabilityfunctions.seleniumreusable;

public class Fashion_page {
	private WebDriver driver;
	private seleniumreusable se;
	public Fashion_page(WebDriver driver) {
		this.driver=DriverFactory.getdDriver();
		PageFactory.initElements(driver, this);
	}
@FindBy(xpath="(//div[@class='yQdBY2'])[3]") private WebElement fashionlink;
@FindBy(xpath="//a[text()='Kids']")private WebElement kidslink;
@FindBy(xpath="//a[text()='Girls Dresses']") private WebElement girlsaddresslink;
@FindBy(xpath="//div[text()='Price -- High to Low']")private WebElement pricelowtohigh;


public void movefashionlink() {
	se=new seleniumreusable(driver);
	se.highleterelement(fashionlink);
	se.mouseover(fashionlink);
}
	
	public void movekidslink() {
		se.highleterelement(kidslink);
		se.mouseover(kidslink);
	
}
public void clickgirlslink() {
	se.highleterelement(girlsaddresslink);
	se.moveelement(girlsaddresslink);
}
public void clickprice() {
	se.highleterelement(pricelowtohigh);
	se.click(pricelowtohigh);
}
}
