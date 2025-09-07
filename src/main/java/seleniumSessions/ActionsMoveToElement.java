package seleniumSessions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;


public class ActionsMoveToElement {
	static WebDriver driver;
	public static void main(String[] args) throws InterruptedException {
	 driver = new ChromeDriver();
	driver.get("https://www.spicejet.com");
	driver.manage().window().maximize();
	
//	Actions action = new Actions(driver);
//	
//	WebElement addons = driver.findElement(By.xpath("//div[text()='Add-ons']"));
//	action.moveToElement(addons).build().perform();
//	Thread.sleep(2000);
//	driver.findElement(By.xpath("//div[text()='Taxi']")).click();
	
	By parentMenu = By.xpath("//div[text()='Add-ons']");
	By childMenu = By.xpath("//div[text()='Taxi']");
	
	menuSubMenuHandlingLevel2(parentMenu ,  childMenu);
	
	}
	
	public static void menuSubMenuHandlingLevel2(By parentMenu , By childMenu) throws InterruptedException {
		Actions action = new Actions(driver);
		action.moveToElement(getElement (parentMenu)).build().perform();
		Thread.sleep(2000);
		driver.findElement(childMenu).click();
	}
	
	
	
	public static WebElement getElement (By locator) {
		return driver.findElement(locator);
	}
	

}
