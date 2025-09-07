package seleniumSessions;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class MultiWindowHandling {

	public static void main(String[] args) throws InterruptedException {
		WebDriver  driver = new ChromeDriver();
		driver.get("https://www.orangehrm.com/en/contact-sales"); //Parent Window
		driver.manage().window().maximize();
		Thread.sleep(6000);
		driver.findElement(By.linkText("OrangeHRM")).click();
		//1.Get The Window Id's:
		Set<String> handles = driver.getWindowHandles();
		Iterator<String> it = handles.iterator();
		String parentWindowId = it.next();
		System.out.println("parentWindowId : " + parentWindowId);
		String childWindowId = it.next();
		System.out.println("childWindowId : " + childWindowId);
		//Switching
		driver.switchTo().window(childWindowId);
		System.out.println("Child Window URL: "+ driver.getCurrentUrl() );
		//Close The Child Window
		driver.close();
		//driver is Lost
		//come back to parent Window
		driver.switchTo().window(parentWindowId);
		System.out.println("Parent Window URL: "+ driver.getCurrentUrl() );
		driver.findElement(By.id("Form_getForm_FullName")).sendKeys("Mahesh");
		driver.quit();
		

	}

}
