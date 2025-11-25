package testCases;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseClass;
import utilities.DataProviders;

/*
 * Data is valid - login success - test pass - logout
 * Data is valid - login failed - test fail
 * 
 * Data is invalid - login success - test fail - logout
 * Data is invalid - login failed - test pass
 * 
 * */

public class TC003_LoginDDT  extends BaseClass
{
	
	
	@Test(dataProvider = "LoginData", dataProviderClass = DataProviders.class,groups = "DataDriven")
	public void verify_loginDDt(String email, String pwd, String exp)
	{
		logger.info(" ********* Starting TC003_LoginDDT  ********** ");
		
		try {
			    //HomePage
				HomePage hp=new HomePage(driver);
				hp.clickaccount();
				hp.login();
				
				//LoginPage
				LoginPage lp=new LoginPage(driver);
				lp.email(email);
				lp.password(pwd);
				lp.login();

				
				
				//Myaccount
				MyAccountPage map=new MyAccountPage(driver);
				boolean targetpage=map.ismsgdisplayed();
				
			
				
				
				if(exp.equalsIgnoreCase("valid"))
				{
					if(targetpage==true)
					{
						map.logout();
						Assert.assertTrue(true);
					}
					else
					{
						Assert.assertTrue(false);
					}
				}
				if(exp.equalsIgnoreCase("invalid"))
				{
					if(targetpage==true)
					{
						map.logout();
						Assert.assertTrue(false);
					}
					else
					{
						Assert.assertTrue(true);
					}
				}
				
				
				
		}
		catch(Exception e)
		{
			Assert.fail();
		}
				
				
				
		logger.info(" ********* finished TC003_LoginDDT  ********** ");

				
				
				
				
				
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}
