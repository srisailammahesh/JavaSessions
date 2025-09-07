package seleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class CusttomCssSelector {

	public static void main(String[] args) {
		
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		
		// CSS : cascaded style sheet
		// CSSSelector: is a locator
		
		//1.id:
		//#id
		//#input-email
		By.cssSelector("#input-email");
		//2.tagname#id
		//input#input-email
		
		//2. class:
		// .class
		// .img-responsive
		// img.img-responsive
		
		//3. id+class:
		//#id.class
		//.class#id
		//input.form-control#input-password
		//#input-password.form-control
		
		//4.  multiple classes: c1 c2 c3...cn
		//.c1.c2.c3...cn
		//.btn.btn-primary
		//.collapse.navbar-collapse.navbar-ex1-collapse
		//tagname.c1.c2.c3...cn
		//div.collapse.navbar-collapse.navbar-ex1-collapse
		//hubspot 
		//.TextInput__StyledInput-sc-6paa7q-0.jNjsNZ
		//amazon
		//.nav-input.nav-progressive-attribute
		//tagname.c1.c2#id
		//.TextInput__StyledInput-sc-6paa7q-0.jNjsNZ#username
		//tagname#id.c1.c2
		
		
		//for other Attributes
		// tagname[attr='value']
		//input[name='email']
		
		// tagname[attr1='value'][attr2='value'][attr3='value']
		// tagname[attr1='value'][attr2='value']#input-email
		
		
		
		// input[id][class][placeholder]--> 2: FEs
		By.cssSelector("input[id][class][placeholder]");
		
		//text in CSS: no support for element text
		
		
		//contains:
		//tagname[attr *= 'value']
		//input[placeholder *='Address']
		
		//Startswith
		//tagname[attr ^= 'value']
		//input[placeholder ^='E-Mail']
		
		//endswith
		//tagname[attr $= 'value']
		//input[placeholder $='Address']
		
		//parent to child:
		//parenttag childtag -->direct + indirect child elements
		//footer > div
		//select#Form_getForm_Country>option
		
		//indexing in css:
		// select#Form_getForm_Country > option:nth-of-type(2) -- 2nd index
		// select#Form_getForm_Country>option:nth-of-type(n)-- all the elements
		// select#Form_getForm_Country>option:first-child 
		// select#Form_getForm_Country>option:last-child
		// select#Form_getForm_Country>option:nth-child(5) --5th child element
		// select#Form_getForm_Country>option:nth-last-child(3) -- from the last fetch 3rd element
		// select#Form_getForm_Country>option:nth-last-child(n) -- all the elements
		
		// select#Form_getForm_Country>option:nth-child(even)
		// select#Form_getForm_Country>option:nth-child(odd)
		// select#Form_getForm_Country>option:nth-of-type(4n-1)
		// select#Form_getForm_Country>option:nth-of-type(4n)
		
		
		//child to parent and child to ancector: no support for backword traversing in css
		
		//sibling : only following sibling is  supported
		// following sibling
		// label[for ='input-email'] + input#input-email
		// select#Form_getForm_Country > option[value='Afghanistan'] + option - only immediate sibling
		// select#Form_getForm_Country > option[value='Afghanistan'] ~ option - all following sibling
		
		//coma in Css
		String impEleCss = "img.img-responsive,input#input-email,input#input-password,input[value='Login']"; //--4 Elements
		
		int impFieldsCount = driver.findElements(By.cssSelector(impEleCss)).size();
		
		if(impFieldsCount==4) {
			System.out.println("all the imp fields are present on the Page");
		}else
		{

			System.out.println("all the imp fields are NOT present on the Page");
			
		}
		
		//Not in Css
		//input.form-control:not(input[name='search'])
		
	}

}
