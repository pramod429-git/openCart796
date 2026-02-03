package pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage {
	
	public LoginPage(WebDriver driver){
		super(driver);
	}
	
	@FindBy(xpath="//input[@id='input-email']")
	WebElement userInput;
	
	@FindBy(xpath="//input[@id='input-password']")
	WebElement pwdInput;
	
	@FindBy(xpath="//input[@value='Login']")
	WebElement loginBtn;
	
	public void setUserInput(String userName) {
		userInput.sendKeys(userName);
	}
	
	public void setPwdInput(String password) {
		pwdInput.sendKeys(password);
	}
	
	public void clickLoginBtn() {
		loginBtn.click();
	}
}
