package seleniumSessions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WaitConcept {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		Thread.sleep(6000);
		
		//Selenium wait -dynamic wait
		//1:Implicitly Wait
		//2:Explicit Wait
		   //2.a: WebDriverWait
		   //2.b: FluentWait
		//wait/timeout = 10 secs
		//ELE found = 2 secs
		

	}

}
