package org.StepDefinition;

import org.openqa.selenium.By;

import BaseClass.BaseCl;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.cucumber.messages.types.Background;

public class Register extends BaseCl {
	

	
    
    @Given("User is on the registration page")
	public void user_is_on_the_registration_page() {
		browserConfigration();
		launchUrl("https://adactinhotelapp.com/");
	}

	@When("User enters first name")
	public void user_enters_first_name() {
		driver.findElement(By.xpath("//input[@id='username']")).sendKeys("Imtiaz");
	}

	@When("User enters last name")
	public void user_enters_last_name() {
		driver.findElement(By.xpath("//input[@id='password']")).sendKeys("Imtiaz@123");
	}
	
	@When("User clicks on submit button")
	public void user_clicks_on_submit_button() {
		
	}

	@Then("User should see registration success message")
	public void user_should_see_registration_success_message() {
	   
	}
}



