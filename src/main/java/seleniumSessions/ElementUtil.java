package seleniumSessions;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;



public class ElementUtil {

	private WebDriver driver;
	private Actions act;

	public ElementUtil(WebDriver driver) {
		this.driver = driver;
		act = new Actions(driver);
	}


	public void dosendKeys(By Locator , String value) {
		if(value == null) {
			throw new ElementException("===Value cannot be NULL===");
		}
		getElement(Locator).sendKeys(value); 
	}

	public void doMultiplesendKeys(By Locator , CharSequence... value) {
		getElement(Locator).sendKeys(value); 
	}


	public WebElement getElement(By Locator) {
		return driver.findElement(Locator);
	}

	public void doClick(By Locator) {
		getElement(Locator).click();

	}

	public  String doElementGetText(By Locator) {
		return getElement(Locator).getText();
	}


	public  String getElementDOMAttributeValue(By locator, String attrName) {
		return getElement(locator).getDomAttribute(attrName);
	}

	public  String getElementDOMpropertyValue(By locator, String propName) {
		return getElement(locator).getDomProperty(propName);
	}


	public  int GetElementCount(By Locator) {
		return getElements(Locator).size();

	}

	public  List<WebElement> getElements(By locator) {
		return driver.findElements(locator);

	}

	public  boolean isElementExist (By Locator) {
		if(GetElementCount( Locator) ==1) {
			System.out.println("The Element: " + Locator + " Is present on The PAGE");
			return true;
		}
		else {
			System.out.println("The Element: " + Locator + " Is NOT present on The PAGE");
			return false;
		}
	}

	public  boolean isElementExist (By Locator, int expectedeleCount) {
		if(GetElementCount( Locator) == expectedeleCount) {
			System.out.println("The Element: " + Locator + " Is present on The  PAGE" +expectedeleCount+ " Time" );
			return true;
		}
		else {
			System.out.println("The Element: " + Locator + " Is NOT present on The PAGE" +expectedeleCount+ " Time" );
			return false;
		}
	}


	public  List<String> getElementsTextList(By Locator ) {
		List<WebElement> elelist = getElements(Locator);
		List<String> eleTextList = new ArrayList<String>();
		for(WebElement e : elelist) {
			String text = e.getText();
			if(text.length()!=0) {
				eleTextList.add(text);
			}
		}
		return eleTextList;
	}


	public  boolean isElementDisplayed(By Locator) {
		try {
			return getElement(Locator).isDisplayed();
		}
		catch(NoSuchElementException e) {
			System.out.println("Element Is NOT Displayed on The PAGE: "+ Locator);
			return false;
		}
	}

	public  void clickElement (By Locator , String eletext) {
		List<WebElement> eleList = getElements(Locator);
		System.out.println("Total Number of Elements: " + eleList.size());
		for(WebElement e :eleList ) {
			String text = e.getText();
			System.out.println(text);
			if(text.contains(eletext)) {
				e.click();
				break;
			}
		}
	}

	public  void doSearch(By searchLocator , String searchKey , By SuggestionsLocator , String suggestionvalue) 
			throws InterruptedException {
		dosendKeys(searchLocator , searchKey);
		Thread.sleep(4000);

		List<WebElement> suggList = getElements(SuggestionsLocator);
		System.out.println("Total number Of Suggestions:" +suggList.size());

		for(WebElement e :suggList ) {
			String text = e.getText();
			System.out.println(text);
			if(text.contains(suggestionvalue)) {
				e.click();
				break;

			}
		}
	}


	//**************************************Select DropDown Utils***********************

	public  void doSelectByIndex(By Locator, int ndex) {
		Select select = new Select(getElement(Locator));
		select.selectByIndex(ndex);
	}

	public  void doSelectByVisibleText(By Locator, String eleText) {
		Select select = new Select(getElement(Locator));
		select.selectByVisibleText(eleText);
	}

	public  void doSelectByValue(By Locator, String value) {
		Select select = new Select(getElement(Locator));
		select.selectByValue(value);
	}


	public  int getDropDownOptionsCount(By Locator) {
		Select select = new Select(getElement(Locator));
		return select.getOptions().size();
	}

	public  List<String> getDropDownValuesList(By Locator) {
		Select select = new Select(getElement(Locator));
		List<WebElement> optionList = select.getOptions();
		System.out.println("Total numbers of Options: " + optionList.size());

		List<String> optionsValueList = new ArrayList<String>();
		for(WebElement e : optionList) {
			String text = e.getText();
			optionsValueList.add(text);

		}
		return optionsValueList;
	}


	public  void selectDropDownValue(By Locator , String Value) {
		List<WebElement> optionList = getElements(Locator);
		System.out.println(optionList.size());

		for(WebElement e :optionList) {
			String text = e.getText();
			if(text.contains("Value")) {
				e.click();
				break;
			}

		}

	}


	public String getDropDownFirstSelectedValue(By Locator) {
		Select select = new Select(getElement(Locator));
		return select.getFirstSelectedOption().getText();
	}

	// Actions Util ***************************************** //

	private void moveToElement(By locator) {
		act.moveToElement(getElement(locator)).perform();
	}

	public  void menuSubMenuHandlingLevel2(By parentMenu , By childMenu) throws InterruptedException {

		moveToElement(parentMenu);
		Thread.sleep(2000);
		doClick(childMenu);
	}

	public  void menuSubMenuHandlingLevel3(By menuLevel1 , By menuLevel2 , By menuLevel3 ) throws InterruptedException {

		doClick(menuLevel1);
		Thread.sleep(2000);
		moveToElement(menuLevel2);
		Thread.sleep(2000);
		doClick(menuLevel3);

	}


	public  void menuSubMenuHandlingLevel4(By menuLevel1 , By menuLevel2 , By menuLevel3 , By menuLevel4 , String actionType ) throws InterruptedException {



		if(actionType.equalsIgnoreCase("click")) {
			doClick(menuLevel1);
		}
		else if(actionType.equalsIgnoreCase("mousehover")){

			moveToElement(menuLevel1);
		}


		Thread.sleep(2000);
		moveToElement(menuLevel2);
		Thread.sleep(2000);
		moveToElement(menuLevel3);
		Thread.sleep(2000);
		doClick(menuLevel4);

	}


	public  void doActionsSendKeys(By Locator , String value) {
		act.sendKeys(getElement(Locator),value).perform();
	}

	public  void doActions(By Locator ) {
		act.click(getElement(Locator)).perform();
	}


	public  void doSendKeysWithPause(By locator,String value, long pauseTime) {

		if(value == null) {
			throw new RuntimeException("===value can not be null");
		}
		char val[] =value.toCharArray();
		for(char ch : val) {
			act
			.sendKeys(getElement(locator), String.valueOf(ch))
			.pause(pauseTime).perform();
		}
	}

	public  void doSendKeysWithPause(By locator,String value) {

		if(value == null) {
			throw new RuntimeException("===value can not be null");
		}
		char val[] =value.toCharArray();
		for(char ch : val) {
			act
			.sendKeys(getElement(locator), String.valueOf(ch))
			.pause(200).perform();
		}
	}


	//***********************************Wait Util*************************

	/**
	 * An expectation for checking that an element is present on the DOM of a page
	 * This does not necessarily mean that the element is visible
	 * @param locator
	 * @param timeout
	 * @return
	 */

	public  WebElement waitforElementPresence(By locator,int timeout) {
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		return wait.until(ExpectedConditions.presenceOfElementLocated(locator));

	}
	/**
	 * An Exception for checking the element os present on the DOM of a Page and Visible
	 * Visibility means that the element is not only displayed but also has a height and width that is greater that 0
	 * @param locator
	 * @param timeout
	 * @return
	 */

	public  WebElement waitforElementVisible(By locator,int timeout) {
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		return wait.until(ExpectedConditions.presenceOfElementLocated(locator));
	}	


	public   Alert waitforAlert(int timeout) {
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		return wait.until(ExpectedConditions.alertIsPresent());	
	}
	public  String getAlertText(int timeout) {
		return waitforAlert(timeout).getText();

	}
	public  void acceptAlert(int timeout) {
		waitforAlert(timeout).accept();	
	}
	public  void dismissAlert(int timeout) {
		waitforAlert(timeout).dismiss();	
	}
	public  void sendkeysInAlert(int timeout, String value) {
		waitforAlert(timeout).sendKeys(value);	
	}

	public  String waitForTitleContains(String fractionTitleValue, int timeout) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));

		try {
			wait.until(ExpectedConditions.titleContains(fractionTitleValue));
		} catch (TimeoutException e) {
			System.out.println("expected title value : "+ fractionTitleValue + " is not present");
		}

		return driver.getTitle();
	}


	public  String waitForTitleIs(String expectedTitleValue, int timeout) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));

		try {
			wait.until(ExpectedConditions.titleIs(expectedTitleValue));
		} catch (TimeoutException e) {
			System.out.println("expected title value : "+ expectedTitleValue + " is not present");
		}

		return driver.getTitle();
	}


	public  String waitForURLContains(String fractionURLValue, int timeout) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));

		try {
			wait.until(ExpectedConditions.urlContains(fractionURLValue));
		} catch (TimeoutException e) {
			System.out.println("expected URL value : "+ fractionURLValue + " is not present");
		}

		return driver.getCurrentUrl();
	}


	public  String waitForURLIs(String epxectedURLValue, int timeout) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));

		try {
			wait.until(ExpectedConditions.urlToBe(epxectedURLValue));
		} catch (TimeoutException e) {
			System.out.println("expected URL value : "+ epxectedURLValue + " is not present");
		}

		return driver.getCurrentUrl();
	}

	public  boolean waitForWindow(int epxectedNoOfWindows, int timeout) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));

		try {
			return wait.until(ExpectedConditions.numberOfWindowsToBe(epxectedNoOfWindows));
		}
		catch (TimeoutException e) {
			System.out.println("expected Number of Windows are incorrect");
			return false;
		}

	}



}
