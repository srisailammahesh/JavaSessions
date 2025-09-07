package seleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SendKeysMethod {

	static WebDriver driver;
	public static void main(String[] args) {
		driver = new ChromeDriver();//browser
//		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
//		
//		String emailId = "Srisailammahesh@gmail.com";
//		StringBuilder emailBuilder = new StringBuilder("Sbhavishya@gmail.com");
//		StringBuffer emailBuffer = new StringBuffer("Smadhulika@gmail.com");
//		driver.findElement(By.id("input-email")).sendKeys(emailBuffer);
		
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/register");
		
		String intialName = "Srisailam";
		String middleName = "Maggi";
		String LastName = "Mahesh";
		
		
		driver.findElement(By.id("input-firstname")).sendKeys(intialName ," ", middleName ," ", LastName);
		
		//Null is not Allowed
		//driver.findElement(By.id("input-lastname")).sendKeys(null);
	   //Keys to send should be a not null CharSequence
		
		By lastName = By.id("input-lastname");
		ElementUtil eleutil = new ElementUtil(driver);
		eleutil.dosendKeys(lastName, null);
		
		
		//SendKeys :
		//Single value is allowed
		//Multiple Values is allowed
		//Null is NOT allowed
		//String, StringBuffer , StringBuilder - allowed
		
	}

}
