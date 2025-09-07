package seleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FrameHandle {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.londonfreelance.org/courses/frames/index.html");
		Thread.sleep(2000);

		driver.switchTo().frame(driver.findElement(By.xpath("//frame[@src='top.html']")));

		String header = driver.findElement(By.tagName("h2")).getText();
		System.out.println(header);

		//come to main page:
		driver.switchTo().defaultContent();

		driver.switchTo().frame(driver.findElement(By.xpath("//frame[@src= 'bot.html' ]")));

		String footer = driver.findElement(By.xpath("//h2[text() = 'Footer ']")).getText();
		System.out.println(footer);

		//come to main page:
		driver.switchTo().defaultContent();
       
		driver.switchTo().frame(driver.findElement(By.xpath("//frame[@src= 'navbar.html' ]")));
		String navigation = driver.findElement(By.xpath("//h3[text () = 'Navigation' ]")).getText();
		System.out.println(navigation);

		driver.quit();

	}

}
