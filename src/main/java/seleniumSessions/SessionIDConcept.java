package seleniumSessions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SessionIDConcept {

	public static void main(String[] args) {
		//1. Open the Browser 
		WebDriver driver = new ChromeDriver();
		
		//2.Enter The URL
		driver.get("https://www.google.com");
		
		//3.Get Page Title
		String title = driver.getTitle();
		System.out.println("PAGE Title: " +title);//Google
		
		//4.Get Page URL
		String url = driver.getCurrentUrl();
		System.out.println("PAGE URL: " +url);
		
		//5.Quit the session
	    driver.quit();//Close Browser
	    
	    
	    driver = new ChromeDriver();
	    driver.get("https://www.google.com");
	    System.out.println(driver.getTitle());

	}

}
