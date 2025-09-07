package seleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FileUploadPopup {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://practice.expandtesting.com/upload");
		
		//tag type=file -- Should be there
		driver.findElement(By.id("fileInput")).sendKeys("C:\\Users\\Dell\\Downloads\\Selenium_WebDriver_CheatSheet.pdf");
			
		//if type=file -- is no there
		//ask Dev to add type = file
		//otherwise we can not automate this use case
		//we can use some 3rd party lib:not all recomended
		//1.Sikuli
		//2.AutoIT --works for only windows OS
		//3.Robot class
		

	}

}
