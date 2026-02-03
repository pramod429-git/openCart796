package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObject.AccountRegistrationPage;
import pageObject.HomePage;
import testBase.BaseClass;

public class T001_AccountRegistration extends BaseClass {
	@Test(groups = {"Sanity","Master"})
	public void verifyRegistration() {
		try {
		logger.info("*****Test Started******");
		HomePage hp=new HomePage(driver);
		hp.myAccModule();
		logger.info("clicked to account");
		hp.registerModule();
		logger.info("clicked to register");
		
		AccountRegistrationPage acp=new AccountRegistrationPage(driver);
		logger.info("filling the info");
		acp.setFstName(randomValue());
		acp.setLstName(randomValue());
		acp.setEmail(randomValue()+"@gmail.com");
		acp.setTelePhone(randomNumber());
		
		String pwd=randomAlphaNumeric();
		acp.setPassword(pwd);
		acp.setConfirmPassword(pwd);
		acp.setCheckBox();
		acp.setCntBtn();
		
		logger.info("validating test");
		String registerMsg=acp.getRegisterMsg();
		System.out.println(registerMsg);
		//Assert.assertEquals(registerMsg, "Your Account Has Been Created!");
		if(registerMsg.equals("Your Account Has Been Created!")) {
			Assert.assertTrue(true);
		}else {
			logger.error("Test failed error");
			logger.debug("Test debug");
			Assert.assertTrue(false);
		}
		
		
		}catch(Exception e) {
			Assert.fail();
		}
		
	}
	
	
}
