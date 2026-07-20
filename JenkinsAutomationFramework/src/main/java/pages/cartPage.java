package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class cartPage {

	WebDriver driver;
	
	@FindBy(css="cart_item_Lable")
	WebElement cartItemLabel;
	
	public cartPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	public String getCartItemName() {
		return cartItemLabel.getText();
	}
}
