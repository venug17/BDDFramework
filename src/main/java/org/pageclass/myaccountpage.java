package org.pageclass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.slf4j.Logger;

public class myaccountpage extends basepage{
	
	private WebDriver driver;
	private Logger log;
	
	private By accountLink = By.linkText("Account");
	private By editLink = By.linkText("Edit your account information");
	private By pwdChangeLink = By.linkText("Change your password");
	private By addressBookLink = By.linkText("Modify your address book entries");
	private By wishListLink = By.linkText("Modify your wish list");
	
	public myaccountpage()
	{
		this.driver = launchDriver.getDriver();
		this.log = launchDriver.getLogger();
	}
	
	public void clickonAccLink()
	{
		WebElement elmAccLink = driver.findElement(accountLink);
		elmAccLink.click();
		log.info("locator "+accountLink +" is clicked" );
		
	}
	
	public boolean verifyMyAccLink()
	{
		boolean elmStatus = driver.findElement(accountLink).isDisplayed();
		log.info("locator "+accountLink +" is "+elmStatus );
		return elmStatus;
		
	}
	
	public boolean verifyEditAccLink()
	{
		boolean elmStatus = driver.findElement(editLink).isDisplayed();
		return elmStatus;
		
	}
	
	public boolean verifyChangePwdLink()
	{
		boolean elmStatus = driver.findElement(pwdChangeLink).isDisplayed();
		return elmStatus;
		
	}
	
	public boolean verifyBookLink()
	{
		boolean elmStatus = driver.findElement(addressBookLink).isDisplayed();
		return elmStatus;
		
	}
	
	public boolean verifyWishListLink()
	{
		boolean elmStatus = driver.findElement(wishListLink).isDisplayed();
		return elmStatus;
		
	}

}
