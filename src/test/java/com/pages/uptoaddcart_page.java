package com.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.Baseclass.DriverFactory;
import com.Baseclass.Library;
import com.Reusabilityfunctions.seleniumreusable;

public class uptoaddcart_page {
	private WebDriver driver;

	private seleniumreusable se;
	public  uptoaddcart_page (WebDriver driver) {
		this.driver=DriverFactory.getdDriver();
		PageFactory.initElements(driver, this);
	}
	@FindBy(xpath="//a[@class='iyMZqb']")private WebElement Loginlink;
	@FindBy(xpath="//a[text()='Login']")private WebElement curseronloginlink;
	@FindBy(xpath="//div[text()='Flipkart Plus Zone']")private WebElement flipcartplusezone;
	@FindBy(xpath="//span[text()='Home & Furniture']")private WebElement HomeFurniturelink;
	@FindBy(xpath="//a[text()='Wall Lamp']")private WebElement WallLamplink;
	@FindBy(xpath="//a[text()='xech Wallchiere Wall Lamp With Bulb']")private WebElement clickonelamp;
	@FindBy(id="pincodeInputId")private WebElement Pincode;
	@FindBy(xpath="//span[text()='Check']")private WebElement checklink;
	
	public void clickloginlink() {
		se=new seleniumreusable(driver);
		se.moveelement(Loginlink);
	}
public void moveloginlink() {
	se=new seleniumreusable(driver);
	se.highleterelement(curseronloginlink);
	se.mouseover(curseronloginlink);
}
public void moveflipkartplusezone() {
	se.highleterelement(flipcartplusezone);
	se.moveelement(flipcartplusezone);
}
public void movehomefurniture() {
	se.highleterelement(HomeFurniturelink);
	se.moveelement(HomeFurniturelink);
}
public void clickwalllamp() {
	se.highleterelement(WallLamplink);
	se.moveelement(WallLamplink);
}
public void clickoneresult() {
	se.scrolldown(clickonelamp);
	se.moveelement(clickonelamp);
}
public void enterpincode() {
	se.windowhandling(clickonelamp);
	Pincode.sendKeys("600242");
}
public void clickchecklink() {
	se.click(checklink);
}



}
