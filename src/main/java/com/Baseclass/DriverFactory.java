package com.Baseclass;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DriverFactory {
	private static ThreadLocal<WebDriver> tlDriver = new ThreadLocal<>();
	 public static void initDriver(String browser) {
		 if(browser.equalsIgnoreCase("chrome")) {
			 WebDriverManager.chromedriver().setup();
			 ChromeOptions options = new ChromeOptions();
			 options.addArguments("---start-maximized");
			 options.addArguments("--remote=-allow-origins=*");
			 tlDriver.set(new ChromeDriver(options));
			  }else if (browser.equalsIgnoreCase("edge")) {
				  WebDriverManager.edgedriver().setup();
				  tlDriver.set(new EdgeDriver());
			  }
		 getdDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	 }
	 public static WebDriver getdDriver() {
		 return tlDriver.get();
	 }
	 
 public static void quitDriver() {
	 if (tlDriver.get() !=null) {
		 try {tlDriver.get().quit();
			
		} catch (Exception e) {
			System.out.println("Error quitting driver:"+ e.getMessage());
		}finally {
			tlDriver.remove();
		}
	 }
 }
}
