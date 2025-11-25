package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;
import testBase.*;
import pageObjects.AccountRegistrationPage;
import pageObjects.HomePage;

public class TC001_AccountRegistrationTest extends BaseClass
{
	
	
	@Test(groups = {"Regression","Master"})
	public void verify_account_registration()
	{
		logger.info("********  TC001_AccountRegistrationTest  **********");
		
		try 
		{
		HomePage hp=new HomePage(driver);
		hp.clickaccount();
		logger.info("clicked on my account link...");
		hp.clickregister();
		logger.info("clicked on register");

		
		
		AccountRegistrationPage ar=new AccountRegistrationPage(driver);
		
		logger.info("providing customer details..........");
		ar.firstname("John");
		ar.lastname("David");
		ar.emailid(randomstring()+"@gamil.com");
		ar.phoneno("1234567890");
		String password=alphanumeric();
		ar.password(password);
		ar.crmpassword(password);
		ar.btnnewsletter();
		ar.policy();
		ar.continuee();
		}
		catch (Exception e)
		{
			logger.error("Test Failed");
			logger.debug("debug logs..");
			Assert.fail();
		}
		
		
		logger.info("********finished TC001_AccountRegistrationTest  **********");
		
	}
	
	

	
	
	
	
	
	

}
