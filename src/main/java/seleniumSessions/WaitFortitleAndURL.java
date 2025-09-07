package seleniumSessions;

import java.time.Duration;
import java.util.concurrent.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WaitFortitleAndURL {
	static WebDriver driver;
	public static void main(String[] args) {
		driver = new ChromeDriver();
		driver.get("https://classic.freecrm.com/index.html");
		driver.manage().window().maximize();
		//		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		//		boolean isTitlePresent = wait.until(ExpectedConditions.titleContains("Free CRM software for customer relationship"));
		//		System.out.println(isTitlePresent);
		//		if(isTitlePresent) {
		//			System.out.println(driver.getTitle());
		//		}

		String title =waitforTitleContains("Free CRM software for customer relationship" , 5);
		System.out.println(title);
	}

	public static String waitforTitleContains(String fractionTitleValue , int timeout) {
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(timeout));
		wait.until(ExpectedConditions.titleContains("fractionTitleValue"));
		return driver.getTitle();
	}
}
