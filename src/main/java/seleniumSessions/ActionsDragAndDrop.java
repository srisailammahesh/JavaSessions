package seleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.interactions.Action;

public class ActionsDragAndDrop {

	static WebDriver driver;
	public static void main(String[] args) throws InterruptedException {
		driver = new ChromeDriver();
		driver.get("https://jqueryui.com/resources/demos/droppable/default.html");
		driver.manage().window().maximize();

		WebElement sourceEle =driver.findElement(By.id("draggable"));
		WebElement targetEle =driver.findElement(By.id("droppable"));

		Actions act = new Actions(driver);
		Action action =  act
				.clickAndHold(sourceEle)
				.moveToElement(targetEle)
				.release()
				.build();


		action.perform();
		
		//return type of build: Action(Interface)
		//return type of perform: void
		
		act.dragAndDrop(sourceEle, targetEle).perform();

	}

}
