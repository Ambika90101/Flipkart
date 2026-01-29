package com.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.Baseclass.DriverFactory;
import com.Baseclass.Library;
import com.Reusabilityfunctions.seleniumreusable;

public class Filter_Page {
	private WebDriver driver;

	private seleniumreusable se;
public Filter_Page (WebDriver driver) {
	this.driver=DriverFactory.getdDriver();
	PageFactory.initElements(driver, this);
}
@FindBy(xpath="(//select[@class='hbnjE2'])[1]")private WebElement MinimumAmount;
@FindBy(xpath="(//select[@class='hbnjE2'])[2]")private WebElement MaximumAmount;
@FindBy(xpath="//div[text()='vivo']")private WebElement Brand;
@FindBy(xpath="//div[text()='4 GB']")private WebElement Ram;
@FindBy(xpath="//div[text()='Battery Capacity']")private WebElement BatteryRow;
@FindBy(xpath="//div[text()='3000 - 3999 mAh']")private WebElement BatteryCapacity;

public void min() {
	se=new seleniumreusable(driver);
	se.dropdown(MinimumAmount, "10000");
	}
public void max() {
	se=new seleniumreusable(driver);
	se.dropdown(MaximumAmount, "20000");
	}
public void brand() {
	se=new seleniumreusable(driver);
	se.click(Brand);
	}
public void ram() {
	se=new seleniumreusable(driver);
  se.scrolldown(Ram);
	se.click(Ram);
	}
public void clickbattery() {
	se=new seleniumreusable(driver);
	se.scrolldown(BatteryRow);
	se.click(BatteryCapacity);
	}
}

