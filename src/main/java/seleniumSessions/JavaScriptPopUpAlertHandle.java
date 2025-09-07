package seleniumSessions;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class JavaScriptPopUpAlertHandle {
	static WebDriver driver;
	public static void main(String[] args) throws InterruptedException {
		driver = new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/javascript_alerts");
		driver.manage().window().maximize();
		//JavaScript Pop-up
		//alert. prompt,confirm
		//Alert API

		//		driver.findElement(By.xpath("//button[text()='Click for JS Alert']")).click();
		//		Thread.sleep(4000);
		//		Alert alert =driver.switchTo().alert();
		//		String text = alert.getText();
		//		System.out.println(text);
		//		alert.accept(); //Clcik On Ok Button
		//      Salert.dismiss(); //Cancel the Alert


		//		driver.findElement(By.xpath("//button[text()='Click for JS Confirm']")).click();
		//		Thread.sleep(4000);
		//		Alert alert = driver.switchTo().alert();
		//		String text = alert.getText();
		//		System.out.println(text);
		//		alert.accept(); //click on Ok
		//		alert.dismiss(); //click on Cancel



		driver.findElement(By.xpath("//button[text()='Click for JS Prompt']")).click();
		Thread.sleep(4000);
		Alert alert = driver.switchTo().alert();
		String text = alert.getText();
		System.out.println(text);
		alert.sendKeys("Srisailam Mahesh");
		Thread.sleep(4000);
		alert.accept(); //click on Ok
		//	alert.dismiss(); //click on Cancel



	}

}
