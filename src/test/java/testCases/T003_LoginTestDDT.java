package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObject.HomePage;
import pageObject.LoginPage;
import pageObject.MyAccPage;
import testBase.BaseClass;
import utilities.DataProviders;

public class T003_LoginTestDDT extends BaseClass {
	
	@Test(dataProvider = "loginData",dataProviderClass = DataProviders.class,groups = "DataDriven")
	public void verifyLoginDDT(String email,String pwd,String rs) {
		
		try {
			logger.info("******T003_LoginTestDDT started********");
			
			logger.info("******Entered to home page********");
			HomePage hp=new HomePage(driver);
			hp.myAccModule();
			hp.loginModule();
			logger.info("******Entered to login page********");
			LoginPage lp=new LoginPage(driver);
			lp.setUserInput(email);
			lp.setPwdInput(pwd);
			lp.clickLoginBtn();
			
			MyAccPage mcp=new MyAccPage(driver);
			/****
			 *  valid input-->login passed-->test passed-->logout
			 *  				login failed-->test failed
			 *  
			 *  invalid input-->login passed-->test failed-->logout
			 *  				login failed-->test passed
			 * 
			 * ****/
			
			if(rs.equalsIgnoreCase("valid")) {
				if(mcp.isMyAccPageExist()) {
					mcp.logout();
					Assert.assertTrue(true);
				}else {
					Assert.assertTrue(false);
				}
			}
			if(rs.equalsIgnoreCase("invalid")) {
				if(mcp.isMyAccPageExist()) {
					mcp.logout();
					Assert.assertTrue(false);
				}else {
					Assert.assertTrue(true);
				}
			}
		}catch(Exception e) {
			Assert.fail();
		}
		logger.info("******finished********");
	}
}
