package seleniumSessions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;

public class BrowseUtil {

	WebDriver driver;
	public WebDriver intiDriver(String browserName) {
		System.out.println("Browser Name :" +browserName );
		
	    switch(browserName.trim().toLowerCase()) {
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
	    	System.out.println("Plase pass correct Browser:" + browserName);
	    	throw new BrowserException("====Invalid Browser====");
	    	
	    }
	    
	    return driver;
		
	}
	
	public void launchUrl (String url) {
		System.out.println("Application Url:" +  url );
		
		if(url == null) {
			throw new BrowserException("====Invalid Browser==== URL can not be NULL");
		}
		if(url.indexOf("http") != 0 ) {
			throw new BrowserException("====Invalid app Url; http(s) is missing====");	
		}
		
		driver.get(url);	
	}
	
	public String getPageTitle() {
		return driver.getTitle();
	}
	
	public String getPageUrl() {
		return driver.getCurrentUrl();
	}
	
	public void closeBrowser() {
		driver.close();
	}
	
	public void quitBrowser() {
		driver.quit();
	}
	
	
}