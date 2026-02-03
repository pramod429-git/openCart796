package pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class MyAccPage extends BasePage {

		public MyAccPage(WebDriver driver){
			super(driver);
		}
		
		@FindBy(xpath="//h2[normalize-space()='My Account']")
		WebElement myAcc;
		
		@FindBy(xpath="//a[@class='list-group-item'][normalize-space()='Logout']")
		WebElement logout;
		
		public void logout() {
			logout.click();
		}
		
		public boolean isMyAccPageExist() {
			try {
				return myAcc.isDisplayed();
			}catch(Exception e) {
				return false;
			}
		}
}
