package pages;



import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


public class LoginPage {
	WebDriver driver;
	
	@FindBy(id = "user-name" )
	WebElement usernameField;
	
	@FindBy(id = "password" )
	WebElement passwordField;
	
	@FindBy(id = "login-button" )
	WebElement loginBtn;
	
	public LoginPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
 public void login(String uname, String pwd) {
	 
	
		usernameField.sendKeys(uname);
		passwordField.sendKeys(pwd);
		loginBtn.click();
	}

}
