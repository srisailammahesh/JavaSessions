package seleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SelectDropDownWithDeselect {

	static WebDriver driver;
	public static void main(String[] args) throws InterruptedException {


		driver = new ChromeDriver();
		driver.get("https://html.com/attributes/select-multiple/");
		driver.manage().window().maximize();

		Select select = new Select(driver.findElement(By.xpath("//select[@multiple]")));
		boolean isMultiple = select.isMultiple();
		System.out.println(isMultiple);
		if(isMultiple) {
			select.selectByVisibleText("American flamingo");
			select.selectByVisibleText("Chilean flamingo");
			select.selectByVisibleText("Lesser flamingo");
		}
		Thread.sleep(2000);
		select.deselectByVisibleText("Chilean flamingo");
		Thread.sleep(2000);
		select.deselectAll();
	}

}
