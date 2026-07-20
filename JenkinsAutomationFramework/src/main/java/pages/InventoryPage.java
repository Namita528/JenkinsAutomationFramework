package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class InventoryPage {
	WebDriver driver;
	
	@FindBy(css=".inventory_item_name")
	WebElement firstItem;
	
	@FindBy(id="add-to-cart-sauce-labs-backpack")
	WebElement addToCartBtn;
	
	@FindBy(className="shopping_cart_link")
	WebElement cartIcon;
	
public InventoryPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public String getFirstItemName() {
		return firstItem.getText();
	}
	
	public void addItemToCart() {
		addToCartBtn.click();
	}
	public void goToCart() {
		cartIcon.click();
	}
}
