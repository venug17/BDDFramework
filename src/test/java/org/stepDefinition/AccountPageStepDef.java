package org.stepDefinition;

import org.apache.logging.log4j.ThreadContext;
import org.openqa.selenium.WebDriver;
import org.pageclass.launchDriver;
import org.pageclass.myaccountpage;
import org.slf4j.Logger;
import org.testng.Assert;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class AccountPageStepDef {
	
	public WebDriver driver;
	public myaccountpage myAccPage;
	public Logger log;
	@Before
	public void fetchDriver(Scenario scenario)
	{
		driver = launchDriver.getDriver();
		log = launchDriver.getLogger();
		ThreadContext.put("scenario", scenario.getName());
		myAccPage = new myaccountpage();
	}
	
	@After
	public void tearDown(Scenario scenario)
	{
		log.info("=== END Scenario: {} | Status={} ===", scenario.getName(), scenario.getStatus());
		if(driver!=null)
			driver.quit();
	}
	
	
	@When("I click on the MyAccount page")
	public void i_click_on_the_my_account_page() {
		myAccPage.clickonAccLink();
	}

	@Then("I should be navigated to MyAccount page")
	public void i_should_be_navigated_to_my_account_page() {
		Assert.assertEquals(myAccPage.verifyMyAccLink(), true);
	}

	@Then("I should check all the account page links")
	public void i_should_check_all_the_account_page_links() {
		Assert.assertEquals(myAccPage.verifyEditAccLink(), true);
		Assert.assertEquals(myAccPage.verifyChangePwdLink(), true);
		Assert.assertEquals(myAccPage.verifyWishListLink(), true);
		Assert.assertEquals(myAccPage.verifyBookLink(), true);
	}	

}
