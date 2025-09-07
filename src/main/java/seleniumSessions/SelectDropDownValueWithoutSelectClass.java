package seleniumSessions;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SelectDropDownValueWithoutSelectClass {

	static WebDriver driver;
	public static void main(String[] args) {
		
		//1: select tag drop down
		//2: select the value from the Dropdown without using select  class methods & its methods
		
		driver = new ChromeDriver();
		driver.get("https://www.orangehrm.com/en/contact-sales");
//		By country = By.id("Form_getForm_Country");
//		By employee = By.id("Form_getForm_NoOfEmployees");
		
//		List<WebElement> optionList = driver.findElements(By.cssSelector("select#Form_getForm_Country > option"));
//		System.out.println(optionList.size());
//		
//		for(WebElement e :optionList) {
//			String text = e.getText();
//			if(text.contains("India")) {
//				e.click();
//				break;
//			}
//			
//		}
		
		By CountryOptions = By.cssSelector("select#Form_getForm_Country > option");
		By employeeOptions = By.cssSelector("select#Form_getForm_NoOfEmployees > option");
		selectDropDownValue(CountryOptions , "India");
		selectDropDownValue(employeeOptions , "200 - 1,000");
	}
	
	public static void selectDropDownValue(By Locator , String Value) {
		List<WebElement> optionList = driver.findElements(Locator);
		System.out.println(optionList.size());
		
		for(WebElement e :optionList) {
			String text = e.getText();
			if(text.contains("Value")) {
				e.click();
				break;
			}
			
		}
		
	}

}
