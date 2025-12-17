
package tests;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;

import Base.BaseTest;
import pages.InventoryPage;
import pages.LoginPage;
import pages.cartPage;

public class AddToCartTest extends BaseTest {
	@Test
	public void VerifyAddToCart() {
		test = extent.createTest("Verify Add To Cart");
		test.info("Test started");
		
		LoginPage lp = new LoginPage(driver);
		lp.login("standard_user","secret_sauce");
		
		InventoryPage ip = new InventoryPage(driver);
		String product = ip.getFirstItemName();
		ip.addItemToCart();
		ip.goToCart();
		
		cartPage cp = new cartPage(driver);
		String cartItem = cp.getCartItemName();
		
		Assert.assertTrue(cartItem.contains(product));
		test.log(Status.PASS, "Item successfully added to cart");
		
	}

}
