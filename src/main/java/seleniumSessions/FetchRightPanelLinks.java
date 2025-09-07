package seleniumSessions;

import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FetchRightPanelLinks {

	static WebDriver driver;
	public static void main(String[] args) {
		driver = new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		
    	By rightPagelinks = By.className("list-group-item");
//		List<WebElement> rightPageLinkList = driver.findElements(rightPagelinks);
//		System.out.println(rightPageLinkList.size());
//		
//		for(WebElement e : rightPageLinkList) {
//			String Text = e.getText();
//			System.out.println(Text);
//		}
    	
    	ElementUtil elUtil  = new ElementUtil(driver);
    	int actLinkCount = elUtil.GetElementCount(rightPagelinks);
    	System.out.println(actLinkCount);
    	
    	if(actLinkCount == 13) {
    		System.out.println("PASS");
    	}
    	
    	List<String> actListText = elUtil.getElementsTextList(rightPagelinks);
    	
    	if(actListText.containsAll(Arrays.asList("Login","Register","Forgotten Password"))) {
    		System.out.println("All The IMP Links are Available in The RightPannel Section");
    		
    	}
	}
}
