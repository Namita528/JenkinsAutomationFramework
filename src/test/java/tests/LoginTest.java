
package tests;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;

import Base.BaseTest;
import pages.InventoryPage;
import pages.LoginPage;

public class LoginTest extends BaseTest {

	@Test
	public void verifyLogin() {
		test = extent.createTest("verify Login");
		
		driver.get("https://www.saucedemo.com/");
		LoginPage lp = new LoginPage(driver);
		lp.login("standard_user", "secret_sauce");
		InventoryPage ip = new InventoryPage(driver);
		String productName = ip.getFirstItemName();
		Assert.assertEquals(productName, "Sauce Labs Backpack");
		test.log(Status.PASS, "Login successful and product visible");
		
	}

}
