package seleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class OpenCartLoginPageTest {

	public static void main(String[] args) {
		BrowseUtil brUtil = new BrowseUtil();
		WebDriver driver = brUtil.intiDriver("chrome");
		brUtil.launchUrl("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		String title = brUtil.getPageTitle();
		VerficationUtil.verifyEquals(title, "Account Login");
		String appURL = brUtil.getPageUrl();
		VerficationUtil.verifyContains(appURL, "route=account/login");
		
		By email = By.id("input-email");
    	By password = By.id("input-password");
    	
    	ElementUtil eleUtil = new ElementUtil(driver);
    	eleUtil.dosendKeys(email, "srisailammahesh@gmail.com");
    	System.out.println("Entered Email");
    	eleUtil.dosendKeys(password, "Bhavishya");
    	System.out.println("Entered password");
    	brUtil.quitBrowser();
    	

	}

}
