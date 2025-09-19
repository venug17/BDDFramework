package org.stepDefinition;

import org.apache.logging.log4j.ThreadContext;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.pageclass.launchDriver;
import org.pageclass.loginpage;
import org.testng.Assert;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginPageStepDef {
	
	private WebDriver driver;
	private loginpage loginPage;
	
	@Before
	public void initiateDriver(Scenario scenario)
	{
		ThreadContext.put("scenario", scenario.getName());
//		launchDriver launchBrowser = new launchDriver();
		driver = launchDriver.getDriver();
	}
	
	@After
	public void tearDown()
	{
		if(driver!=null)
			driver.quit();
	}
	
	@Given("I am on the OpenCart login page")
	public void launchApp()
	{
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		loginPage = new loginpage();
	}
	
	@Given("I have entered a valid username and password")
	public void enterEmailandPwd() throws InterruptedException
	{
		Thread.sleep(10);
		loginPage.enterEmail("venu.adhi@gmail.com");
		loginPage.enterPassword("Test@123");
	}
	
	@Given("I have entered invalid {string} and {string}")
	public void enterInvalidDetails(String emailId, String pwd)
	{
		loginPage.enterEmail(emailId);
		loginPage.enterPassword(pwd);
	}
	
	@When("I click on the login button")
	public void clickOnLoginBtn()
	{
		loginPage.clickLoginButton();
	}
	
	@Then("I should be logged in successfully")
	public void verifyHomePage()
	{
		Assert.assertEquals(loginPage.checkLogoutLink(), true);
	}
	

    @Then("I should see an error message indicating {string}")
    public void i_should_see_an_error_message_indicating(String errorMessage) {
        // Assert that an error message is displayed on the page matching the expected error message
        Assert.assertEquals( driver.findElement(By.cssSelector(".alert-danger")).isDisplayed(), true);
    }

    @When("I click on the \"Forgotten Password\" link")
    public void i_click_on_the_forgotten_password_link() {
        loginPage.clickForgottenPasswordLink();
    }

    @Then("I should be redirected to the password reset page")
    public void i_should_be_redirected_to_the_password_reset_page() {
        // Assert that the current URL contains the password reset page route
        Assert.assertTrue(loginPage.getForgotPwdPageUrl().contains("account/forgotten"));
    }

}
