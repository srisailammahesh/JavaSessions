package seleniumSessions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.*;

public class WebDriverBasics {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.google.com");
		
		String title = driver.getTitle();
		
		System.out.println("PAGE Title: " +title);
		
		if(title.equals("Google")) {
			System.out.println("title is correct-- PASS");
			
		}
		else{
			System.out.println("title is NOT correct-- FAIL");
		}
driver.quit();
	}

}
