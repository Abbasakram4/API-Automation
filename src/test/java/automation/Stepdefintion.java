package automation;

import Base.TestBase;
import POM.HomePageWebelement;
import POM.LoginPageWebelements;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

// Scenario  Outline 
// POM 
// KARATE AUTOMATION 

public class Stepdefintion {
	
	LoginPageWebelements lw ;
	HomePageWebelement hw ;
	
	@Given("A user tries to launch the browser")
	public void a_user_tries_to_launch_the_browser() {
	    
		TestBase.browserSetup();
		lw = new LoginPageWebelements();
		hw = new HomePageWebelement();
		
	}
	@When("A user tries to launch the application")
	public void a_user_tries_to_launch_the_application() {
		TestBase.geturl("https://www.saucedemo.com/");
	}
	@Then("A user tries to passs the valid username and valid password")
	public void a_user_tries_to_passs_the_valid_username_and_valid_password() {
		hw.ValidCred();
	}
	@And("A user click the login button")
	public void a_user_click_the_login_button() {
		hw.click();
	}
	@Then("User takes the screenshot")
	public void user_takes_the_screenshot() {
		TestBase.ts("Takes1");
	}
	
	@Then("User takes the screenshot1")
	public void user_takes_the_screenshot1() {
		TestBase.ts("Takes2");
	}
	@And("Validate user is launched to home screen")
	public void validate_user_is_launched_to_home_screen() {
	   
		hw.checkLogin();
		
	}
	@Then("close the browser")
	public void close_the_browser() {
		TestBase.teardown();
	}
	
	@Then("A user tries to passs the Invalid username and Invalid password")
	public void a_user_tries_to_passs_the_invalid_username_and_invalid_password() {
	   
		lw.InValidCred();
	}
	
	@Then("Validate user is seen with the error message")
	public void validate_user_is_seen_with_the_error_message() {
	  
		lw.checkerror();
	}
	
	@Then("A user tries to passs the valid {string} and Invalid {string}")
	public void a_user_tries_to_passs_the_valid_and_invalid(String string, String string2) {
	    
		lw.un.sendKeys(string);
		lw.pass.sendKeys(string2);
	}



}
