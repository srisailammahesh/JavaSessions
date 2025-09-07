package seleniumSessions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ImplicitlyWaitConcept {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10)); // Sel 4.0
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		
		//ImplicitlyWait -- Method
		//global wait - once its applied, it will be there througout the session
		//it will be applicable for all the Web Elements
		//and its applicable only for web elements
		//not applicable for non web elements: title, url, alerts, windows
		
		driver.findElement(By.id("input-email")).sendKeys("test@gmail.com");
		driver.findElement(By.id("input-password")).sendKeys("test@123");
		driver.findElement(By.xpath("//input[@value='Login']")).click();

	}

}
