package BaseClass;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class BaseCl {
	public static WebDriver driver;
	
	public static void browserConfigration() {
		
		 driver = new EdgeDriver();	
		

	}
	
	public static void launchUrl(String url) {
		
		driver.get(url);

	}
	
	public static void max() {
		
		driver.manage().window().maximize();

	}
	
	public static void FillTextbox(WebElement driver , String value) {
		
		driver.sendKeys(value);
		
		
	}
	
	public static void buttonClick(WebElement driver) {
		driver.click();

	}
	public static void sleep(long time) throws InterruptedException {
		
		Thread.sleep(time);

	}
	
}


