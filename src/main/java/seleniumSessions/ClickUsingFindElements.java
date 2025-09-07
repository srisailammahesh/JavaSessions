package seleniumSessions;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ClickUsingFindElements {

	static WebDriver driver;
	public static void main(String[] args) {
		driver = new ChromeDriver();
		//driver.get("https://www.google.com/");
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		
//		List<WebElement> footerList = driver.findElements(By.xpath("//footer//a"));
//		System.out.println("Total Footer Links: " + footerList.size());
//		for(WebElement e :footerList ){
//			String text = e.getText();
//			System.out.println(text);
//			if(text.equals("Contact Us")) {
//				e.click();
//				break;
//			}
//		}
		
	By footerLinks =	By.xpath("//footer//a") ;
	//clickElement(footerLinks,"Privacy Policy");
	
	By rightPanelLinks = By.className("list-group-item");
	clickElement(rightPanelLinks,"Forgotten Password");
	
   }
	
	public static void clickElement (By Locator , String eletext) {
		 List<WebElement> eleList = driver.findElements(Locator);
		 System.out.println("Total Number of Elements: " + eleList.size());
		 for(WebElement e :eleList ) {
			String text = e.getText();
			System.out.println(text);
			if(text.contains(eletext)) {
				e.click();
				break;
			}
		 }
	}

}
