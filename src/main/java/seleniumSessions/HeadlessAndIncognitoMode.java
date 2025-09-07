package seleniumSessions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

public class HeadlessAndIncognitoMode {

	//headless: no browser is launched
	//testing is happening behind the scene
	//adv:
	//1: Speed
	//2:useful in CI/CD pipline --Linux machine/docker


	public static void main(String[] args) {
		//		ChromeOptions co = new ChromeOptions();
		//		co.addArguments("--headless");
		//		co.addArguments("--incognito");
		//		WebDriver driver = new ChromeDriver(co);

		//		FirefoxOptions fo = new FirefoxOptions();
		//		fo.addArguments("--headless");
		//		fo.addArguments("--incognito");
		//		WebDriver driver = new FirefoxDriver(fo);

		EdgeOptions eo = new EdgeOptions();
		//eo.addArguments("--headless");
		eo.addArguments("--InPrivate");
		WebDriver driver = new EdgeDriver(eo);

		//Safari browser wont support for headless

		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		System.out.println(driver.getCurrentUrl());
		System.out.println(driver.getTitle());

		driver.quit();


	}

}
