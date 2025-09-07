package seleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocatorsConcept {
	static WebDriver driver;
	
	public static void main(String[] args) {
		driver = new ChromeDriver();//browser
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		
		//1. ID - unique Attribute 
//		driver.findElement(By.id("input-email")).sendKeys("Srisailammahesh@gmail.com");
//		driver.findElement(By.id("input-password")).sendKeys("Bhavishya");
		
		
		//2. Name: attribute - can be Duplicate
//		driver.findElement(By.name("email")).sendKeys("Srisailammahesh@gmail.com");
//        driver.findElement(By.name("password")).sendKeys("Bhavishya");
		
		//3. className : attribute - can be Duplicate
//		driver.findElement(By.className("form-control")).sendKeys("Srisailammahesh@gmail.com");
//		driver.findElement(By.className("img-responsive")).click();
		
//		By imagelogo = By.className("img-responsive");
//		doClick(imagelogo);
	
		//4. Xpath : its not a attribute its an address of the element in DOM
//		driver.findElement(By.xpath("//*[@id=\"input-email\"]")).sendKeys("Srisailammahesh@gmail.com");
//		driver.findElement(By.xpath("//*[@id=\"input-password\"]")).sendKeys("Bhavishya");
//		driver.findElement(By.xpath("//*[@id=\"content\"]/div/div[2]/div/form/input")).click();
	
//		By email = By.xpath("//*[@id=\"input-email\"]");
//		By password = By.xpath("//*[@id=\"input-password\"]");
//		By loginBtn = By.xpath("//*[@id=\"content\"]/div/div[2]/div/form/input");
//		
//		dosendKeys(email,"Srisailammahesh@gmail.com");
//		dosendKeys(password,"Bhavishya");
//		doClick(loginBtn);
		
		
		//5 CssSelector : its not a attribute
//		driver.findElement(By.cssSelector("#input-email")).sendKeys("Srisailammahesh@gmail.com");
//		driver.findElement(By.cssSelector("#input-password")).sendKeys("Bhavishya");
//		driver.findElement(By.cssSelector("#content > div > div:nth-child(2) > div > form > input")).click();
		
//		By email = By.cssSelector("#input-email");
//		By password = By.cssSelector("#input-password");
//		By loginBtn = By.cssSelector("#content > div > div:nth-child(2) > div > form > input");
//		
//		dosendKeys(email,"Srisailammahesh@gmail.com");
//		dosendKeys(password,"Bhavishya");
//		doClick(loginBtn);
		
		//6 LinkText - only for links 
		//link : htmltag : <a>
		//driver.findElement(By.linkText("About Us")).click();
		//driver.findElement(By.linkText("Forgotten Password")).click();
		
//		By forgotpwd = By.linkText("Forgotten Password");
//		doClick(forgotpwd);
		
		//7. partialLinkText - only for links 
//		driver.findElement(By.partialLinkText("Forgotten")).click();
		
		
		//8. tagName : html tag
//		String header = driver.findElement(By.tagName("h2")).getText();
//		System.out.println(header);
		
		
		By pageHeader = By.tagName("h2");
		String header = doElementGetText(pageHeader);
		System.out.println("page header: "+header);
	}
	
	public static void doClick(By Locator) {
		getElement(Locator).click();
		
	}

	public static WebElement getElement(By locator) {
	
		return driver.findElement(locator);
	}

	public static void dosendKeys(By Locator , String value) {
		getElement(Locator).sendKeys(value); 
	}
	
	public static String doElementGetText(By Locator) {
		return getElement(Locator).getText();
	}
	

}
