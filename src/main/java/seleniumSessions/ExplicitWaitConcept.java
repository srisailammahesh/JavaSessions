package seleniumSessions;

import java.time.Duration;
import java.util.function.Function;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ExplicitWaitConcept {
	static WebDriver driver;
	public static void main(String[] args) {
		// WebDriverWait(c) -- Extends--> FluentWait(c)[until(){}+indv methods] -- implements --> Wait(I)-until();
		//{No Methods}

		//exp Wait:
		//1. can be applied for specific element on the basis of some condition
		//2. no need to apply as a global Wait
		//3. it can be applied for all the non web elements : alerts ,URL ,title,windows

		driver = new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		By emailid = By.id("input-email");
		By password = By.id("input-password");
		By loginBtn = By.xpath("//input[@value='Login']");
//		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
//		WebElement emailEle = wait.until(ExpectedConditions.presenceOfElementLocated(emailid));
//		emailEle.sendKeys("srsailammahesh@gmail.com");
//		driver.findElement(password).sendKeys("Test@123");
//		driver.findElement(loginBtn).click();
		
		//waitforElementPresence(emailid,10).sendKeys("srsailammahesh@gmail.com");
		waitforElementVisible(emailid,10).sendKeys("srsailammahesh@gmail.com");
		getElement(password).sendKeys("Test@123");
		getElement(loginBtn).click();
	}

	/**
	 * An expectation for checking that an element is present on the DOM of a page
	 * This does not necessarily mean that the element is visible
	 * @param locator
	 * @param timeout
	 * @return
	 */

	public static WebElement waitforElementPresence(By locator,int timeout) {
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		return wait.until(ExpectedConditions.presenceOfElementLocated(locator));

	}
	/**
	 * An Exception for checking the element os present on the DOM of a Page and Visible
	 * Visibility means that the element is not only displayed but also has a height and width that is greater that 0
	 * @param locator
	 * @param timeout
	 * @return
	 */
	
	public static WebElement waitforElementVisible(By locator,int timeout) {
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		return wait.until(ExpectedConditions.presenceOfElementLocated(locator));

	}	

	public static WebElement getElement(By locator) {
		return driver.findElement(locator);

	}
}
