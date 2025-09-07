package seleniumSessions;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WaitForAlert {
	static WebDriver driver;
	public static void main(String[] args) {
		driver = new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/javascript_alerts");
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//button[text()='Click for JS Alert']")).click();
		//		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		//		Alert alert =wait.until(ExpectedConditions.alertIsPresent());
		//		System.out.println(alert.getText());
		//		alert.accept();
	}
	public static  Alert waitforAlert(int timeout) {
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		return wait.until(ExpectedConditions.alertIsPresent());	
	}
	public static String getAlertText(int timeout) {
		return waitforAlert(timeout).getText();

	}
	public static void acceptAlert(int timeout) {
		waitforAlert(timeout).accept();	
	}
	public static void dismissAlert(int timeout) {
		waitforAlert(timeout).dismiss();	
	}
	public static void sendkeysInAlert(int timeout, String value) {
		waitforAlert(timeout).sendKeys(value);	
	}


}
