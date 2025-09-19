package org.pageclass;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class launchDriver {
	
	private static WebDriver driver;
	private static final Logger log = LoggerFactory.getLogger(launchDriver.class);
	
	public static WebDriver initDriver()
	{
		if(driver == null)
		{
			driver = new ChromeDriver();
			log.info("driver is launched");
		}
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		return driver;
	}
	
	public static WebDriver getDriver()
	{
		return initDriver();
	}
	
	public static Logger getLogger()
	{
		return log;
	}

}
