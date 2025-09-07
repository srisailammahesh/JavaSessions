package seleniumSessions;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FindElementsUtil {

	static WebDriver driver;
	public static void main(String[] args) {
		driver = new ChromeDriver();
		//driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		driver.get("https://www.amazon.in/");
		
		By links = By.tagName("a");
		By images = By.tagName("img");
//		int TotalLinks  = getElements(links).size();
//		int TotalImages = getElements(images).size();
		
		int TotalLinks  = GetElementCount(links);
		int TotalImages = GetElementCount(images);
		System.out.println("Total Number of Links: " + TotalLinks );
		System.out.println("Total Number of Images: " + TotalImages);
		List<String> ActualLinkTextList = getElementsTextList(links);
		for(String e : ActualLinkTextList) {
			System.out.println(e);
		}
		
//		if	(ActualLinkTextList.contains("Login")) {
//			System.out.println("Login is Present -- PASS");	
//		}
//		
//		if	(ActualLinkTextList.contains("Register")) {
//			System.out.println("Register.. is Present -- PASS");	
//		}
//		
//		List<String> expLinkTextList =Arrays.asList("Login","Register");
//		
//		if (ActualLinkTextList.containsAll(expLinkTextList)) {
//			System.out.println("All Imp Links are Present in the PAGE..");
//		}
		
	}
	
	
	public static List<String> getElementsTextList(By Locator ) {
		List<WebElement> elelist = getElements(Locator);
		List<String> eleTextList = new ArrayList<String>();
		for(WebElement e : elelist) {
			String text = e.getText();
			if(text.length()!=0) {
				eleTextList.add(text);
			}
		}
		return eleTextList;
	}

	
	public static int GetElementCount(By Locator) {
		return getElements(Locator).size();
		
	}
	
	public static List<WebElement> getElements(By locator) {
		return driver.findElements(locator);
	}
}
