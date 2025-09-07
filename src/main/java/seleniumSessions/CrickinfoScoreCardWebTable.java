package seleniumSessions;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CrickinfoScoreCardWebTable {

	static WebDriver driver;
	public static void main(String[] args) throws InterruptedException {
		driver = new ChromeDriver();//browser
		driver.get("https://www.espncricinfo.com/series/major-league-cricket-2025-1481991/mi-new-york-vs-washington-freedom-29th-match-1482020/full-scorecard");
		driver.manage().window().maximize();
		Thread.sleep(8000);
		
		//span[text()='Tajinder Singh']/ancestor::td/following-sibling::td//span/span
		
//		String wkttackerName = driver
//		.findElement
//		(By.xpath("//span[text()='Tajinder Singh']/ancestor::td/following-sibling::td//span/span")).getText();
//       System.out.println(wkttackerName);
//       
//        wkttackerName = driver
//    			.findElement
//    			(By.xpath("//span[text()='Kunwarjeet Singh']/ancestor::td/following-sibling::td//span/span")).getText();
//    	       System.out.println(wkttackerName);
		
		
		//span[text()='Tajinder Singh']/ancestor::td/following-sibling::td[contains(@class,'ds-text-right')]
		
		//span[text()='Monank Patel']/ancestor::td/following-sibling::td[contains(@class,'ds-text-right')]
		
	
	   String wkttackerName = getWickttakerName ("Tajinder Singh");
       System.out.println(wkttackerName);
       
       wkttackerName = getWickttakerName ("Kunwarjeet Singh");
       System.out.println(wkttackerName);
       
       
       List<String> tajscore = getscoreCardList("Tajinder Singh");
       System.out.println(tajscore);
       
       List<String> Kunwarjeetscore = getscoreCardList("Kunwarjeet Singh");
       System.out.println(tajscore);
	}
	
	
	
public static String getWickttakerName (String batsmanName) {
	
	String wkttackerName = driver
			.findElement
			(By.xpath("//span[text()='"+ batsmanName +"']/ancestor::td/following-sibling::td//span/span")).getText();
	return wkttackerName;
	
	       
	
}

public static List<String> getscoreCardList(String playerName) {
	List<WebElement> scoreCardList = driver
			.findElements(By.xpath("//span[text()='"+playerName+"']/ancestor::td/following-sibling::td[contains(@class,'ds-text-right')]"));
	
	List<String> scorelist = new ArrayList<String>();
	
	for(WebElement e:scoreCardList) {
		String text = e.getText();
		if(text.length()!=0) {
			System.out.println(text);
			scorelist.add(text);
			
		}
	}
	return scorelist;
	
}
}
