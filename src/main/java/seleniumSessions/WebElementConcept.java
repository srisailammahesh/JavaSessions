package seleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebElementConcept {

	static WebDriver driver;
	
	public static void main(String[] args) {
		driver = new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		
		//Create aWebElement(FE) + Perform action(click,sendkeys,getText,isDisplayed)
		
		//1st
//		driver.findElement(By.id("input-email")).sendKeys("Srisailammahesh@gmail.com");
//		driver.findElement(By.id("input-password")).sendKeys("Bhavishya");
		
		//2nd
//		WebElement emailEle = driver.findElement(By.id("input-email"));
//		WebElement pwdEle = driver.findElement(By.id("input-password"));
//		emailEle.sendKeys("srisailammahesh@gmail.com");
//		pwdEle.sendKeys("Bhavishya");
		
		//3rd: By LOcator
//		By email = By.id("input-email");
//		By password = By.id("input-password");
//		WebElement emailEle = driver.findElement(email);
//		WebElement pwdEle = driver.findElement(password);
//		emailEle.sendKeys("srisailammahesh@gmail.com");
//		pwdEle.sendKeys("Bhavishya");
 
		//4th By LOcator + generic util(method) - GetElement
//		By email = By.id("input-email");
//		By password = By.id("input-password");
//		getElement(email).sendKeys("srisailammahesh@gmail.com");
//		getElement(password).sendKeys("Bhavishya");
		
		//5th By LOcator + generic util(method)  - GetElement , sendKeys()
//		By email = By.id("input-email");
//		By password = By.id("input-password");
//		dosendKeys(email,"srisailammahesh@gmail.com");
//		dosendKeys(password,"Bhavishya");
		
		
		//6th By LOcator + generic util(method)  - GetElement , sendKeys() in ElementUtil class
		By email = By.id("input-email");
    	By password = By.id("input-password");
    	
    	ElementUtil eleUtil = new ElementUtil(driver);
    	eleUtil.dosendKeys(email, "srisailammahesh@gmail.com");
    	eleUtil.dosendKeys(password, "Bhavishya");
		
	}
	
//	public static WebElement getElement(By Locator) {
//		return driver.findElement(Locator);
//	}
//	public static void dosendKeys(By Locator , String value) {
//		getElement(Locator).sendKeys(value); 
//	}
	

}
