package seleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ElementIsDisabled {

	static WebDriver driver;
	public static void main(String[] args) {
		driver = new ChromeDriver();//browser
		driver.get("https://seleniumpractise.blogspot.com/2016/09/");
		
		boolean flag = driver.findElement(By.id("pass")).isEnabled();
		System.out.println(flag);

		boolean flag1 = driver.findElement(By.id("fname")).isEnabled();
		System.out.println(flag1);
	}

}
