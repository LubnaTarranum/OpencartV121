package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage
{
	
	
	//constructor
	WebDriver driver;
	
	
	public HomePage(WebDriver driver)
	{
		super(driver);
	}
	
	
	//locators
	@FindBy(xpath="//span[normalize-space()='My Account']")
	WebElement btnmyaccount;
	
	
	@FindBy(xpath="//ul[@class='dropdown-menu dropdown-menu-right']//a[normalize-space()='Register']")
	WebElement register;
	
	
	

     @FindBy(xpath="//ul[@class='dropdown-menu dropdown-menu-right']//a[normalize-space()='Login']")     //created in step 5
     WebElement login;;
	
	
	//action method
	
	public void clickaccount() 
	{
		btnmyaccount.click();
	}
	
	
	
	public void clickregister()
	{
		register.click();
	}


	public void login()
	{
		login.click();
	}
	
	
	

}
