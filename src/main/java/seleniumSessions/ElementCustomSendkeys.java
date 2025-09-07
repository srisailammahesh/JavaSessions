package seleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ElementCustomSendkeys {

	static WebDriver driver;
	public static void main(String[] args) {
		driver = new ChromeDriver();//browser
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/register");
		
		By firstName = By.id("input-firstname");
		ElementUtil eleutil = new ElementUtil(driver);
		eleutil.doMultiplesendKeys(firstName, "Mahesh" ," " ,"Srisailam" , " " ,"Maggi");

	}

}
