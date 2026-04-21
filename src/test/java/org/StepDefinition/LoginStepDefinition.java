package org.StepDefinition;

import org.openqa.selenium.By;

import BaseClass.BaseCl;
import io.cucumber.core.internal.com.fasterxml.jackson.databind.deser.Deserializers.Base;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginStepDefinition extends BaseCl{

	@Given("User is on login page")
	public void user_is_on_login_page() {
		
		browserConfigration();
		launchUrl("https://www.facebook.com/");
	    
	}
	
	@When("User enters usernames and passwords")
	public void user_enters_username_and_password() {
	    driver.findElement(By.xpath("//input[@name='email']")).sendKeys("8056275314");
	    driver.findElement(By.xpath("//input[@name='pass']")).sendKeys("8056275314");
	}

	@When("User clicks on login button")
	public void user_clicks_on_login_button() {
	  driver.findElement(By.xpath("(//div[@role='none'])[1]")).click();
	}

	@Then("User should be navigated to home page")
	public void user_should_be_navigated_to_home_page() {
	}
	
	
	
	
	

	

}
