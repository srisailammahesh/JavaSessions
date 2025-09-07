package seleniumSessions;

public class XpathConcepts {

	public static void main(String[] args) {
		//Xpath:
		//Its Not an attribute
		//Its the address of the element in html DOM
		
		//1.absolute Xpath (full Xpath) never use this Xpath
		// /html/body/div[2]/div/div/div/div[2]/div/form/div[1]/input
		
		
		//2.relative/custom Xpath:
		
        //A. with single attribute: //htmltag[@attr='value']
		//input[@name='email']
		//input[@id='input-email']
		//input[@placeholder='E-Mail Address']
		
		//input[@name='password']
		//input[@id='input-password']
		//img[@title='naveenopencart']
		
		//B. with multiple attribute:  //htmltag[@attr='value' and @attr='value']		
		//img[@title='naveenopencart' and @alt='naveenopencart']
		//input[@type='submit' and @value='Login']
		
		//C. with the text: button, link, para, header, label //htmltag[text()='value']
		//h2[text()='New Customer']
		//h2[text()='Returning Customer']
		//a[text()='Delivery Information']
		
		//D.text() and attribute: //htmltag[text()='value' and @attr='value']	
		//a[text()='Order History' and @class='list-group-item']	
		
		
		//E. contains with attribute: //htmltag[contains(@attr,'value')]
		//input[contains(@placeholder,'E-Mail')]
		//input[contains(@placeholder,'Password')]
		
		
		//F: contains() with  one attribute  and another attribute without contains
		//htmltag[contains(@attr, 'value') and @attr2 = 'value']
		//input[contains(@placeholder, 'E-Mail') and @id = 'input-email']
		
		//7: contains () with text();
		//htmltag[contains(text(),'value']
		//h2[contains(text(),'Returning')]
		//p[contains(text(),'shop faster')]
		
		
		//8: contains() with text() and contains() with attribute
		//html[contains(text(),'value') and contains(@attr, 'value')]
		//a[contains(text(),'Forgotten' )and contains(@class, 'list-group-item')]
		
		
		
		//9: starts-with
		
		//htmltag[starts-with(text(),'value')]
		//a[starts-with(text(),'Recurring')]
		
		//htmltag[starts-with(@attr,'value')]
		//input[starts-with(@placeholder,'E-Mail')]
		
		
		//Parent to child
		//a:direct child Element: /
		//b: indirect + direct child Element: //
		
		
		//div[@class='form-group']/input[@id='input-email']
		//div[@class='form-group']/label[@for='input-email']
		//div[@class='list-group']/a
		//div[@class='well']/form//a
		//select[@id='Form_getForm_Country']//option
		//div[@class='form-group']//a
		
		//html/body/div -2
		//html/body//div -40
		
		//xpath axes:
		
		//div[@class='form-group']/child::input[@id='input-email']
		
		//div[@class='form-group']/input[@id='input-email']
		
		//div[@class='list-group']/child::a
		//div[@class='list-group']/a
		
		//child to parent --backward traversing
		//footer/../..
		
		//input[@id='input-email']/..
		//input[@id='input-email']/parent::div[@class='form-group']
		
		
		//child to ancestor
		//input[@id='input-email']/ancestor::div
		
		//sibling to sibling
		//label[@for='input-email']/following-sibling::input
		//input[@id='input-email']/preceding-sibling::label
		//option[@value='Australia']/preceding-sibling::option
		
		
		//Indexing in Xpath
		//(//form//input[@id])[3]
		//(//form//input[@id])[position()=3]
		//(//form//input[@id])[last()]
		//(//form//input[@id])[last()-1]
		
		
		// (//div[text()='Let Us Help You']/following-sibling::ul//a)[last()]
		// ((//div[contains(@class,'navFooterLinkCol navAccessibility')])[last()]//a)[last()]
		// ((//div[@class='navFooterVerticalRow navAccessibility']/div[contains(@class,'navFooterLinkCol navAccessibility')])[last()]//a)[last()]
	
		//select[@id='Form_getForm_Country']/option[position() mod 2 = 0]  == even
		//select[@id='Form_getForm_Country']/option[position() mod 1 = 0]  == odd
	
	}

}
