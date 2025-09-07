package seleniumSessions;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WebDriver;

import java.net.MalformedURLException;
import java.net.URL;

public class NavigationTo {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		
		//driver.get("https://www.google.com/");
		//driver.navigate().to("https://www.google.com/");
		
		
		try {
		    driver.navigate().to(new URL ("https://www.google.com/"));
		} catch (MalformedURLException e) {
			e.printStackTrace();
			
		}
		
		System.out.println(driver.getTitle());

	}

}
