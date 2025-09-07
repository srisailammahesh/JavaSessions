package seleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ActionsClickSendKeys {

	static WebDriver driver;
	public static void main(String[] args) throws InterruptedException {
		driver = new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		driver.manage().window().maximize();

		By email = By.id("input-email");
		By password = By.id("input-password");
		By loginBtn = By.xpath("//input[@value='Login']");
		Actions act = new Actions(driver);
		act.sendKeys(driver.findElement(email),"srisailammahesh@gmail.com").perform();
		act.sendKeys(driver.findElement(password),"srisailammahesh").perform();
		act.click(driver.findElement(loginBtn)).perform();
		
		//click = moveToElement + click on middle of the Element
		//sendkeys = click + _sendkeys
		//sendkeys = moveToElement + click on middle of the Element + _sendkeys
	}
	public static void doActionsSendKeys(By Locator , String value) {
		Actions act = new Actions(driver);
		act.sendKeys(getElement(Locator),value).perform();
	}
	
	public static void doActions(By Locator ) {
		Actions act = new Actions(driver);
		act.click(getElement(Locator)).perform();
	}
	
	public static WebElement getElement(By Locator) {
		return driver.findElement(Locator);
		
	}
	
}
