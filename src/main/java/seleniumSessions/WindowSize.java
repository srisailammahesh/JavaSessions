package seleniumSessions;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WindowSize {
	static WebDriver driver;
	public static void main(String[] args) {
		driver = new ChromeDriver();
		Dimension dim =new Dimension(430,932);
		driver.manage().window().setSize(dim);
		driver.get("https://selectorshub.com/xpath-practice-page/");


	}

}
