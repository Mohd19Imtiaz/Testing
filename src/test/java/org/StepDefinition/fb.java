package org.StepDefinition;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class fb {

	WebDriver driver;
	
	@Given("User launches the browser")
	public void user_launches_the_browser() {
		driver = new ChromeDriver();
	}

	@Given("User navigates to {string}")
	public void user_navigates_to(String string) {
		driver.get("https://www.facebook.com/");
	}
	
	
	@When("User enters usernames {string}")
	public void user_enters_usernames(String string) {
		driver.findElement(By.xpath("//input[@name='email']"));
	}

	@When("User enters passwords {string}")
	public void user_enters_passwords(String string) {
		driver.findElement(By.xpath("//input[@name='pass']")); 
	}

	@When("User clicks login button")
	public void user_clicks_login_button() {
		driver.findElement(By.xpath("(//div[@role='none'])[1]")).click();
	    
	}

	@Then("User should see home page")
	public void user_should_see_home_page() {
		System.out.println("Login successful");
	}

	@Then("User should see error message")
	public void user_should_see_error_message() {
		System.out.println("Login failed");
	}

	@Then("User should see {string}")
	public void user_should_see(String result) {
		System.out.println("Result: " + result);
	}
	@When("User enters username {string}")
	public void user_enters_usernameS(String string) {
		driver.findElement(By.xpath("//input[@name='email']")).sendKeys("8056");
	}

	@When("User enters password {string}")
	public void user_enters_passwordS(String string) {
		driver.findElement(By.xpath("//input[@name='pass']")).sendKeys("7053");
	}
	
}
