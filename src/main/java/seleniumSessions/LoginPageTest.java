package seleniumSessions;

public class LoginPageTest {

	public static void main(String[] args) {
		BrowseUtil brUtil = new BrowseUtil();
		brUtil.intiDriver("chrome");
		brUtil.launchUrl("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		String title = brUtil.getPageTitle();
		VerficationUtil.verifyEquals(title, "Account Login");
		String appURL = brUtil.getPageUrl();
		VerficationUtil.verifyContains(appURL, "route=account/login");
		brUtil.quitBrowser();

	}

}
