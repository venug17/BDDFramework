package org.pageclass;


import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class loginpage extends basepage {

	
	private By emailInput = By.name("email");
	private By pwdInput = By.name("password");
	private By loginButton = By.xpath("//input[@type='submit']");
    private By forgottenPasswordLinkLocator = By.linkText("Forgotten Password");
    private By logoutLinkLocator = By.linkText("Logout");
	
	
	//methods
	public void enterEmail(String emailId)
	{
		WebElement emailInputElm = waitforElementPresent(emailInput);
		log.info("Entering email id "+ emailId);
		emailInputElm.sendKeys(emailId);
	}
	
	public void enterPassword(String password)
	{
		WebElement pwdInputElm = waitforElementPresent(pwdInput);
		log.info("Entering the password");
		pwdInputElm.sendKeys(password);
	}
	
	public void clickLoginButton()
	{
		WebElement loginBtnElm = waitforElementPresent(loginButton);
		loginBtnElm.click();
	}
	
	 public void clickForgottenPasswordLink() {
	        WebElement forgottenPasswordLink = waitforElementPresent(forgottenPasswordLinkLocator);
	        forgottenPasswordLink.click();
	    }

	    public boolean checkForgotPwdLink(){
	        return waitforElementPresent(forgottenPasswordLinkLocator).isDisplayed();
	    }

	    public boolean checkLogoutLink(){
	        return waitforElementPresent(logoutLinkLocator).isDisplayed();
	    }

	    public void login(String email, String password) {
	        enterEmail(email);
	        enterPassword(password);
	        clickLoginButton();
	    }

	    public String getForgotPwdPageUrl(){
	        String forgotPwdPageUrl = getPageURL();
	        return forgotPwdPageUrl;
	    }

}
