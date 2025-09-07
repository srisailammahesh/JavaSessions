package seleniumSessions;

public class VerficationUtil {
	

	public static Boolean verifyEquals(String actualValue, String expectedValue) {
		if(actualValue.equals(expectedValue)) {
			System.out.println("actualValue " + actualValue + " is equal to " + expectedValue);
			return true;
		}
		else {
			System.out.println("actualValue " + actualValue + " is NOT equal to " + expectedValue);
		return false;
		}
	}
	
	public static Boolean verifyEquals(int actualValue, int expectedValue) {
		if(actualValue == expectedValue) {
			System.out.println("actualValue " + actualValue + " is equal to " + expectedValue);
			return true;
		}
		else {
			System.out.println("actualValue " + actualValue + " is NOT equal to " + expectedValue);
		return false;
		}
	}
	
	public static Boolean verifyContains(String actualValue , String fractionValue) {
		
		if(actualValue.contains(fractionValue)) {
			System.out.println("fractionValue : " + fractionValue + " is present in " + actualValue );
			return true;
		}
		else {
			System.out.println("fractionValue : " + fractionValue + " is NOT present in " + actualValue );
		return false ;}
		
		
	}

}
