package seleniumSessions;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebTableConcept {

	static WebDriver driver;
	public static void main(String[] args) throws InterruptedException {
		driver = new ChromeDriver();//browser
		driver.get("https://selectorshub.com/xpath-practice-page/");
		driver.manage().window().maximize();
		Thread.sleep(8000);
		
		//driver.findElement(By.xpath("//a[text()='Joe.Root']/parent::td/preceding-sibling::td/input[@type='checkbox']")).click();
		
		////a[text()='Joe.Root']/parent::td/preceding-sibling::td/input[@type='checkbox']
		/////a[text()='John.Smith']/parent::td/preceding-sibling::td/input[@type='checkbox']
		
		selectUser("Joe.Root");
		
		selectUser("John.Smith");
		
		List<String> joeinfo = getUserInfoList("Joe.Root");
		System.out.println(joeinfo);
		List<String> jhoninfo = getUserInfoList("John.Smith");
		System.out.println(jhoninfo);
		
		//a[text()='John.Smith']/parent::td/following-sibling::td
	
	}
	
	public static List<String> getUserInfoList(String Username) {
		
		List<WebElement> userInfoList = driver
				.findElements(By.xpath("//a[text()='John.Smith']/parent::td/following-sibling::td"));
		
		System.out.println(userInfoList.size());
		List<String> infoList = new ArrayList<String>();
		
		for(WebElement e :userInfoList) {
			String text = e.getText();
			System.out.println(text);
		}
		return infoList;
	}
	
	public static void selectUser(String Username) {
		driver
		.findElement
		(By.xpath("//a[text()='"+Username+"']/parent::td/preceding-sibling::td/input[@type='checkbox']"))
		.click();
	}

}
