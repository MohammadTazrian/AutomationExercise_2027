package com.stepdef;

import org.openqa.selenium.WebDriver;

import com.generic.DriverManager;
import com.pagefactory.MasterPageFactory;
import com.util.ConfigReader;
import com.util.Highlighter;
import com.util.Screenshot;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class AutoExStepDef {
	WebDriver driver;
	MasterPageFactory mpf;

	@Given("Open the browser")
	public void open_the_browser() {

		DriverManager dm = new DriverManager();
		driver = dm.getDriver(driver, ConfigReader.getConfigValue("Browser"));
	}

	@Given("Pass the AutomationExercise URL {string}")
	public void pass_the_automation_exercise_url(String string) {
		driver.navigate().to(ConfigReader.getConfigValue("URL"));

	}

	@When("Click on Signup\\/Login button on Homepage")
	public void click_on_signup_login_button_on_homepage() {

		mpf = new MasterPageFactory(driver);

		mpf.getMainPageLoginBtn().click();
	}

	@When("Enter the email {string}")
	public void enter_the_email(String string) {
		Highlighter.addColor(driver, mpf.getEmail());
		mpf.getEmail().sendKeys(ConfigReader.getConfigValue("Email"));
	}

	@When("Enter the Password {string}")
	public void enter_the_password(String string) {
		Highlighter.addColor(driver, mpf.getPassword());
		mpf.getPassword().sendKeys(ConfigReader.getConfigValue("Password"));
	}

	@When("Click on the Login button")
	public void click_on_the_login_button() {
		mpf.getLoginBtn().click();
	}

	@Then("Verify Logout button is visible")
	public void verify_logout_button_is_visible() {
		String textVerify = mpf.getLogoutBtn().getText();
		System.out.println(textVerify);

	}

	@Then("Validate Login is successful")
	public void validate_login_is_successful() {
		Screenshot.getScreenShot(driver, "Login Page Picture");
	}

	@Given("Quit all browser")
	public void quit_all_browser() {
		driver.quit();
	}

}
