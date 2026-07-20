
package tests;
import com.aventstack.extentreports.Status;

import Base.BaseTest;
import pages.LoginPage;
import pages.LogoutPage;

public class LogoutTest extends BaseTest {
	
	public void verifyLogout() {
		
		test = extent.createTest("verify Logout");
		LoginPage lp = new LoginPage(driver);
		lp.login("standard_user","secret_sauce");
		
		LogoutPage logout = new LogoutPage(driver);
		logout.logout();
		test.log(Status.PASS, "Logout successful");
		
	}

}
	