package testCases;


import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseClass;

public class TC002_LoginTest extends BaseClass
{
	
	
	@Test(groups= {"Sanity","Master"})
	public void verify_account()
	{
		
		logger.info("*********** Starting TC002_LoginTest ********");
		try {
		//HomePage
		HomePage hp=new HomePage(driver);
		hp.clickaccount();
		hp.login();
		
		//LoginPage
		LoginPage lp=new LoginPage(driver);
		lp.email(p.getProperty("email"));
		lp.password(p.getProperty("password"));
		lp.login();

		
		
		//Myaccount
		MyAccountPage map=new MyAccountPage(driver);
		boolean targetpage=map.ismsgdisplayed();
		
		Assert.assertTrue(targetpage);
		
		logger.info("*********** finished TC002_LoginTest ********");

		}
		catch(Exception e)
		{
			Assert.fail();
		}
		
		logger.info("*********** finished TC002_LoginTest ********");

	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}
