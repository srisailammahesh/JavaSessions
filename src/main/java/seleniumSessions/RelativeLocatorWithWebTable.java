package seleniumSessions;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.locators.RelativeLocator;

import static org.openqa.selenium.support.locators.RelativeLocator.with;

public class RelativeLocatorWithWebTable {
	static WebDriver driver;

	public static void main(String[] args) {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://selectorshub.com/xpath-practice-page/");

		//selectUserName("Joe.Root");
		WebElement usernameEle = driver.findElement(By.linkText("Joe.Root"));
		
		String abovePlayer = driver.findElement(with(By.tagName("a")).above(usernameEle)).getText();
		System.out.println(abovePlayer);
		
		String belowPlayer = driver.findElement(with(By.tagName("a")).below(usernameEle)).getText();
		System.out.println(belowPlayer);
		
		String rightUserRole = driver.findElement(with(By.tagName("td")).toRightOf(usernameEle)).getText();
		System.out.println(rightUserRole);
		
		List<WebElement> belowLinklist = driver.findElements(with(By.tagName("a")).below(usernameEle));
		System.out.println(belowLinklist.size());
		
		for(WebElement e : belowLinklist) {
			System.out.println(e.getText());
		}

	}

	public static void selectUserName(String username) {
		WebElement usernameEle = driver.findElement(By.linkText(username));
		driver.findElement(RelativeLocator.with(By.name("chkSelectRow[]")).toLeftOf(usernameEle)).click();
	}

}
