/**
 * 
 */
package seleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

/**
 * 
 */
public class ActionAcceabalityTabSequence {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/register");
		WebElement firstName = driver.findElement(By.id("input-firstname"));
		Actions act = new Actions(driver);
		act.sendKeys(firstName,"Mahesh")
		.pause(500)
		.sendKeys(Keys.TAB)
		.sendKeys("srisailam")
		.pause(500)
		.sendKeys(Keys.TAB)
		.sendKeys("srisailam37@yahoo.com")
		.pause(500)
		.sendKeys(Keys.TAB)
		.sendKeys("1234567890")
		.pause(500)
		.sendKeys(Keys.TAB)
		.sendKeys("srisailam37")
		.pause(500)
		.sendKeys(Keys.TAB)
		.sendKeys("srisailam37")
		.pause(500)
		.sendKeys(Keys.TAB)
		.pause(500)
		.sendKeys(Keys.TAB)
		.pause(500)
		.sendKeys(Keys.TAB)
		.pause(500)
		.sendKeys(Keys.SPACE) //CheckBOX
		.pause(500)
		.sendKeys(Keys.TAB)
		.pause(500)
		.sendKeys(Keys.ENTER)
		.build().perform();

	}

}
