package seleniumSessions;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class MultipleElements {
	
	static WebDriver driver;
	
	public static void main(String[] args) {
		
		//Fetch Total number of Links on The Page
		//Then print the Text of Each Link on the Console , Make sure Blank Text is NOT Printed
		
		//links -- htmltag : <a>
		
		driver = new ChromeDriver();
    	driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
    	//driver.get("https://www.amazon.in/");
		List<WebElement> LinksList = driver.findElements(By.tagName("a"));
		int totalLinks = LinksList.size();
		System.out.println("Total Links: " + totalLinks);
		
		//Print the Text of Each Link: Iterate this List: Using for Loop
		//index for LOOP
		
		for(int i=0 ; i<totalLinks; i++) {
			String text = LinksList.get(i).getText();
			if(text.length()!=0) {
			System.out.println(text);
			}
		}
         
		System.out.println("*******************************");
		//For each LOOP
		for(WebElement e : LinksList ) {
			String text = e.getText();
			if(text.length()!=0) {
				System.out.println(text);
				}
		}
		
		System.out.println("*******************************");
		
		//total number if Images on The Page
		
		List<WebElement> imgList = driver.findElements(By.tagName("img"));
		int imgCount = imgList.size();
		System.out.println("Total Numbers OF Images : " + imgCount);
		
	}

}
