package seleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ClickSendKeysOnDisabledElement {

	static WebDriver driver;
	public static void main(String[] args) {
		driver = new ChromeDriver();//browser
		driver.get("https://seleniumpractise.blogspot.com/2016/09/");
		
		//driver.findElement(By.id("pass")).sendKeys("Mahesh");
		//if Element is Disabled : SendKeys -- ElementNotInteractableException: element not interactable

		driver.findElement(By.id("pass")).click();
		//if Element is Disabled : Click -- No Exception will return 
	}

}
