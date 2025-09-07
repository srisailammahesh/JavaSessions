package seleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class StaticWebTable {

	static WebDriver driver;
	public static void main(String[] args) throws InterruptedException {
		driver = new ChromeDriver();//browser
		driver.get("https://www.w3schools.com/html/html_tables.asp");
		driver.manage().window().maximize();
		Thread.sleep(4000);

		getTableData(1);
		getTableData(3);
		
	}

	public static void getTableData(int columNumber) {
		String beforexpath = "//table[@id=\"customers\"]/tbody/tr[";
		String afterxpath = "]/td["+columNumber+"]";
		int rowcount = driver.findElements(By.xpath("//table[@id='customers']//tr")).size();	
		for(int row =2;row<=rowcount ;row++) {
			String xpath = beforexpath + row + afterxpath;
			String text= driver.findElement(By.xpath(xpath)).getText();
			System.out.println(text);
		}
	}
}
