package seleniumSessions;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ElementIsPresent {

	static WebDriver driver;
	public static void main(String[] args) {
		driver = new ChromeDriver();
		//driver.get("https://www.google.com/");
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		
		By emailId = By.id("input-email");
		By forgotPwdLink = By.linkText("Forgotten Password");
//		List<WebElement> eleList = driver.findElements(emailId);
//		if(eleList.size() ==1) {
//			System.out.println("Element is Present on THE Page");
//		}
//		else {
//			System.out.println("Element is NOT Present on THE Page");
//		}
		
		if(isElementExist(emailId)) {
			System.out.println("PASS");
		}
		else
		{
			System.out.println("FAIL");
		}
		
		
		if(isElementExist(forgotPwdLink, 2)){
			
			System.out.println("PASS");
		}
		
		else {
			System.out.println("FAIL");
		}
}

	
	public static boolean isElementExist (By Locator) {
		if(driver.findElements(Locator).size() ==1) {
			System.out.println("The Element: " + Locator + " Is present on The PAGE");
			return true;
		}
		else {
			System.out.println("The Element: " + Locator + " Is NOT present on The PAGE");
			return false;
		}
	}
	
	public static boolean isElementExist (By Locator, int expectedeleCount) {
		if(driver.findElements(Locator).size() == expectedeleCount) {
			System.out.println("The Element: " + Locator + " Is present on The  PAGE" +expectedeleCount+ " Time" );
			return true;
		}
		else {
			System.out.println("The Element: " + Locator + " Is NOT present on The PAGE" +expectedeleCount+ " Time" );
			return false;
		}
	}
}
