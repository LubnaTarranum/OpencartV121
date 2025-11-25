package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AccountRegistrationPage extends BasePage
{
	
	WebDriver driver;
	
	
	//constructor
	public AccountRegistrationPage(WebDriver driver)
	{
		super(driver);
	}
	
	
//locators

@FindBy(xpath="//input[@id='input-firstname']")
WebElement txtfirstname;

@FindBy(xpath="//input[@id='input-lastname']")
WebElement txtlastname;

@FindBy(xpath="//input[@id='input-email']")
WebElement txtemailid;

@FindBy(xpath="//input[@id='input-telephone']")
WebElement txtphoneno;

@FindBy(xpath="//input[@id='input-password']")
WebElement txtpassword;

@FindBy(xpath="//input[@id='input-confirm']")
WebElement txtcrmpassword;

@FindBy(xpath="//input[@value='0']")
WebElement btnnewsletter;

@FindBy(xpath="//input[@name='agree']")
WebElement chkpolicy;

@FindBy(xpath="//input[@value='Continue']")	
WebElement btncontinuee;

	
	
	
//action methods



public void firstname(String name)
{
	txtfirstname.sendKeys(name);
}
	
	
public void lastname(String lname)
{
	txtlastname.sendKeys(lname);
}



public void emailid(String id)
{
	txtemailid.sendKeys(id);
}


public void phoneno(String no)
{
	txtphoneno.sendKeys(no);
}


public void password(String pwd)
{
	txtpassword.sendKeys(pwd);
}


public void crmpassword(String cpwd)
{
	txtcrmpassword.sendKeys(cpwd);
}


public void btnnewsletter()
{
	btnnewsletter.click();
}


public void policy()
{
	chkpolicy.click();
}


public void continuee()
{
	btncontinuee.click();
}


}
