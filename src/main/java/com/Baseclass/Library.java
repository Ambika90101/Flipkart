package com.Baseclass;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.log4testng.Logger;

public class Library {
	public static WebDriver driver;
	public static Properties prop;
	protected static Logger Logger;
	public void launchapplication() throws IOException {
		
		
		
	FileInputStream fis = new FileInputStream("C:\\Users\\sachi\\eclipse-workspace\\FlipkartEndtoend\\src\\test\\resources\\property\\config.properties");
	prop= new Properties();
	prop.load(fis);
	Logger=Logger.getLogger(Library.class);
	
	try {
		if (prop.getProperty("browser").equalsIgnoreCase("chrome")) {
			driver= new ChromeDriver();
			 Logger.info("************************ Chrome browser lounched *********************");
			
			}else if (prop.getProperty("browser").equalsIgnoreCase("edge")) {
				driver=new EdgeDriver();
				 Logger.info("************************ Chrome edge lounched *********************");
			}
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get(prop.getProperty("url"));
		
	}
		catch(Exception e) {
			System.out.println("browser didnot launch");
			
		}
		
	}
	
	public void teardown() {
		//driver.quit

}

}
