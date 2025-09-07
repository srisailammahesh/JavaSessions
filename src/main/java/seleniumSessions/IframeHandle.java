package seleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class IframeHandle {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();//browser - chrome

		//page
		driver.get("https://www.formsite.com/templates/registration-form-templates/vehicle-registration-form/");//page
		Thread.sleep(3000);
		
		driver.findElement(By.cssSelector("img[title='Vehicle-Registration-Forms-and-Examples']")).click();
		
		Thread.sleep(3000);
		
		driver.switchTo().frame(driver.findElement(By.xpath("//iframe[contains(@id,'frame-one')]")));
		
		driver.findElement(By.id("RESULT_TextField-1")).sendKeys("test automation");
		driver.findElement(By.id("RESULT_TextField-3")).sendKeys("Selenium");
		driver.findElement(By.id("RESULT_TextArea-5")).sendKeys("Learning Demo");
		driver.findElement(By.id("RESULT_TextField-8")).sendKeys("Madhulika");
		driver.findElement(By.id("RESULT_TextField-9")).sendKeys("Bhavishya");
		driver.findElement(By.id("RESULT_TextField-10")).sendKeys("Mahesh");
		driver.findElement(By.id("RESULT_TextField-11")).sendKeys("TESTING");
		driver.findElement(By.id("RESULT_TextField-12")).sendKeys("BANGALORE");
		driver.findElement(By.id("RESULT_TextField-14")).sendKeys("560093");
		driver.findElement(By.id("RESULT_TextField-15")).sendKeys("0123456789");
		driver.findElement(By.id("RESULT_TextField-16")).sendKeys("Srisailammahesh@test.com");
		driver.findElement(By.id("FSsubmit")).submit();
		
		//come to main page:
		driver.switchTo().defaultContent();
		
		String header = 
					driver.findElement(By.cssSelector("h3.details__form-preview-title")).getText();
		System.out.println(header);
		driver.quit();
		
		
	}

}