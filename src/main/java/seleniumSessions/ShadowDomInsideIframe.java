package seleniumSessions;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ShadowDomInsideIframe {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://selectorshub.com/shadow-dom-in-iframe/");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		//Browser --> page --> iframe --> Shadow Dom --> element 
		driver.switchTo().frame("pact");

		String script = ( "return document.querySelector(\"#snacktime\").shadowRoot.querySelector(\"#tea\")");
		JavascriptExecutor js = (JavascriptExecutor)driver;
		//DOM HTML Element to WebElement
		WebElement teaName = (WebElement)js.executeScript(script);

		teaName.sendKeys("Masala Tea");

	}

}
