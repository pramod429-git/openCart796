package pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AccountRegistrationPage extends BasePage {
	
	public AccountRegistrationPage(WebDriver driver){
		super(driver);
	}
	
	@FindBy(xpath="//input[@id='input-firstname']")
	WebElement fstNameInput;
	
	@FindBy(xpath="//input[@id='input-lastname']")
	WebElement lstNameInput;
	
	@FindBy(xpath="//input[@id='input-email']")
	WebElement emailInput;
	
	@FindBy(xpath="//input[@id='input-telephone']")
	WebElement telephoneInput;
	
	@FindBy(xpath="//input[@id='input-password']")
	WebElement passwordInput;
	
	@FindBy(xpath="//input[@id='input-confirm']")
	WebElement confPaswordInput;
	
	@FindBy(xpath="//input[@name='agree']")
	WebElement policyCheckBox;
	
	@FindBy(xpath="//input[@value='Continue']")
	WebElement continueBtn;
	
	@FindBy(xpath="//div[@id='content']//h1")
	WebElement ConfirmRegisterMsg;
	
	public void setFstName(String fstName) {
		fstNameInput.sendKeys(fstName);
	}
	public void setLstName(String lstName) {
		lstNameInput.sendKeys(lstName);
		}
	public void setEmail(String email) {
		emailInput.sendKeys(email);
	}
	public void setTelePhone(String tlNumber) {
		telephoneInput.sendKeys(tlNumber);
	}
	public void setPassword(String pwd) {
		passwordInput.sendKeys(pwd);
	}
	public void setConfirmPassword(String cPwd) {
		confPaswordInput.sendKeys(cPwd);
	}
	public void setCheckBox() {
		policyCheckBox.click();
	}
	public void setCntBtn() {
		continueBtn.click();
	}
	public String getRegisterMsg() {
		try {
			return ConfirmRegisterMsg.getText();
		}catch(Exception e) {
			return e.getMessage();
		}
	}
}
