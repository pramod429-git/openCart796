package pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage {
	
	public HomePage(WebDriver driver){
		super(driver);
	}
	
	@FindBy(xpath="//a[@title='My Account']")
	WebElement account;

	@FindBy(xpath="//a[normalize-space()='Register']")
	WebElement register;
	
	@FindBy(xpath="//a[normalize-space()='Login']")
	WebElement login;
			
	public void myAccModule() {
		account.click();
	}
	
	public void registerModule() {
		register.click();
	}
	
	public void loginModule() {
		login.click();
	}
}
