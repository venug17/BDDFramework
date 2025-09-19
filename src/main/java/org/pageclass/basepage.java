package org.pageclass;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public abstract class basepage {
	
	protected WebDriver driver;
	protected Logger log = LoggerFactory.getLogger(getClass());
	protected WebDriverWait wait;
	
	private final static int DEFAULT_TIMEOUT = 10;
	public basepage()
	{
		this.driver = launchDriver.getDriver();
		this.log = launchDriver.getLogger();
		wait = new WebDriverWait(driver, Duration.ofSeconds(DEFAULT_TIMEOUT));
	}
	
	protected WebElement waitforElementVisibility(By locator)
	{
		log.debug("Waiting for visibility of element: {}", locator);
		return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
	}
	
	protected WebElement waitforElementClickable(By locator)
	{
		log.debug("Waiting for visibility of element: {}", locator);
		return wait.until(ExpectedConditions.elementToBeClickable(locator));
	}
	
	protected WebElement waitforElementPresent(By locator)
	{
		log.debug("Waiting for visibility of element: {}", locator);
		return wait.until(ExpectedConditions.presenceOfElementLocated(locator));
	}
	
	public String getPageURL()
	{
		return driver.getCurrentUrl();
	}

}
