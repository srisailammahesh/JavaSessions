package seleniumSessions;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GoogleScearch {

	static WebDriver driver;
	public static void main(String[] args) throws InterruptedException {
		driver = new ChromeDriver();
		driver.get("https://www.google.com/");
		driver.manage().window().maximize();
		//driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		
		By seachLocator = By.name("q");
		By suggestionsLocator = By.xpath("//div[@class='wM6W7d']/span");
		doSearch(seachLocator , "Naveen Automation" ,suggestionsLocator ,"youtube" );
		
	}

	public  static void doSearch(By searchLocator , String searchKey , By SuggestionsLocator , String suggestionvalue) throws InterruptedException {
		driver.findElement(searchLocator).sendKeys(searchKey);
		Thread.sleep(4000);
		List<WebElement> suggList = driver.findElements(SuggestionsLocator);
		System.out.println(suggList.size());
		System.out.println("Total number Of Suggestions:" +suggList.size());
		for(WebElement e :suggList ) {
			String text = e.getText();
			System.out.println(text);
			if(text.contains(suggestionvalue)) {
				e.click();
				break;
				
			}
		}
	}
	
}
