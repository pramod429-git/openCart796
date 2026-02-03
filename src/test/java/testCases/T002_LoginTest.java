package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObject.HomePage;
import pageObject.LoginPage;
import pageObject.MyAccPage;
import testBase.BaseClass;

public class T002_LoginTest extends BaseClass {
	
	@Test(groups = {"Regression","Master"})
	public void verifyLogin() {
		try {
		HomePage hp= new HomePage(driver);
		hp.myAccModule();
		hp.loginModule();

		LoginPage lp=new LoginPage(driver);
		lp.setUserInput(p.getProperty("emailID"));
		lp.setPwdInput(p.getProperty("password"));
		lp.clickLoginBtn();
		
		MyAccPage macp= new MyAccPage(driver);
		boolean result=macp.isMyAccPageExist();
		Assert.assertTrue(result);
		}catch(Exception e) {
			Assert.fail();
		}
		
	}
	
}
