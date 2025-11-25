package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class MyAccountPage extends BasePage
{
	
	
	public MyAccountPage(WebDriver driver)
	{
		super(driver);
	}
	
	
	
	
	@FindBy(xpath="//h2[normalize-space()='My Account']")            //myaccount page heading
	WebElement msgheading;
	
	@FindBy(xpath="//a[@class='list-group-item'][normalize-space()='Logout']")
	WebElement btnlogout;
	
	// to check if the message displayed or not
	public boolean ismsgdisplayed()
	{
		try 
		{
			return(msgheading.isDisplayed());
		}
		catch(Exception e)
		{
			return false;
		}
		
	}
	
	public void logout()
	{
		btnlogout.click();
	}
	
	
	

}
