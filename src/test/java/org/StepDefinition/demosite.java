package org.StepDefinition;

import org.openqa.selenium.By;

import BaseClass.BaseCl;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;

public class demosite extends BaseCl {

	
	@Given("Browser lauch")
	public void Browser_lauch () {
	    
		browserConfigration();
		launchUrl("https://demoqa.com/automation-practice-form");
		
	}
	
	@When("User enters 1st name")
	public void user_enters_1st_name() {
		driver.findElement(By.xpath("//input[@id='firstName']")).sendKeys("Imtiaz");
	}

	@When("User enters las name")
	public void user_enters_las_name() {
		driver.findElement(By.xpath("//input[@id='lastName']")).sendKeys("Mohamed");
	}

	@When("User enters Email")
	public void user_enters_email() {
		driver.findElement(By.xpath("//input[@placeholder='name@example.com']")).sendKeys("Mohamedimtiaz1996@gmail.com");
	}

	@When("User selects gender")
	public void user_selects_gender() {
		driver.findElement(By.xpath("//input[@id='gender-radio-1']")).click();
	}


}
