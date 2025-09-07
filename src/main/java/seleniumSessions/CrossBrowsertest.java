package seleniumSessions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;

public class CrossBrowsertest {
	
	static WebDriver  driver ;
	
	public static void main(String[] args) {
		
		String browser = "opera";
		
		
		switch(browser.toLowerCase().trim()) {
		case "chrome":
			driver = new ChromeDriver();
			break;
		case "firefox":
			driver = new FirefoxDriver();
			break;
		case "edge":
			driver = new EdgeDriver();
			break;
		case "safari":
			driver = new SafariDriver();
			break;
		default:
			System.out.println("Please pass the correct Browser..." + browser);
			throw new BrowserException("====Invalid Browser");
			
		
		}
		
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		
		String title = driver.getTitle();
		System.out.println("Page Title: " + title);
		if(title.equals("Account Login")) {
			System.out.println("Title is Correct");
		}
		else {
			System.out.println("Title is NOT Correct");
		}
		
		String pageurl = driver.getCurrentUrl();
		System.out.println("page Url:" + pageurl );
		if(pageurl.contains("route=account/login")) {
			System.out.println("Url is Correct");
			
		}
		else {
			System.out.println("Url is NOT Correct");
		}
			
		driver.quit();
	}
	

}
