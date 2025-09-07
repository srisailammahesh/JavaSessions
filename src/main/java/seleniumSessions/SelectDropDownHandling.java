package seleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SelectDropDownHandling {
 static WebDriver driver;
	public static void main(String[] args) {
		//htmltag: <select/>
		//class: Select class in  selenium to handle select tag drop down
		//if select  html tag is not present, then we can not use Select Class
		
      driver = new ChromeDriver();
      driver.get("https://www.orangehrm.com/en/contact-sales");
      By country = By.id("Form_getForm_Country");
      By employee = By.id("Form_getForm_NoOfEmployees");
      
//      WebElement countryEle = driver.findElement(country);
//      Select select_country = new Select(countryEle);
//     // select_country.selectByIndex(5); // Index-Position Number
//     // select_country.selectByVisibleText("India"); // check the text of the option
//      select_country.selectByValue("Iran"); // check the value attribute
//      
//      WebElement employeeEle = driver.findElement(employee);
//      Select select_employee = new Select(employeeEle);
//      //select_employee.selectByContainsVisibleText("51 - 200");
//      select_employee.selectByValue("200 - 1,000");
      
//      doSelectByIndex(country ,5);
//      doSelectByIndex(employee ,2);
      
//      doSelectByVisibleText(country , "India");
//      doSelectByVisibleText(employee , "51 - 200");
      
      doSelectByValue(country , "Iraq");
      doSelectByValue(employee,"200 - 1,000");
      
	}
	
	public static void doSelectByIndex(By Locator, int ndex) {
		Select select = new Select(getElement(Locator));
		select.selectByIndex(ndex);
	}
	
	public static void doSelectByVisibleText(By Locator, String eleText) {
		Select select = new Select(getElement(Locator));
		select.selectByVisibleText(eleText);
	}
	
	public static void doSelectByValue(By Locator, String value) {
		Select select = new Select(getElement(Locator));
		select.selectByValue(value);
	}


	public static WebElement getElement(By Locator) {
		return driver.findElement(Locator);
	}
	
}
