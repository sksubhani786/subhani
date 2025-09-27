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
	
	@FindBy(xpath = "//h2[text()='My Account']")
	WebElement Myaccountpge;
	@FindBy(xpath = "//div[@class=\"list-group\"]//a[text()='Logout']")
	WebElement btn_logout;
	
	public boolean isMyAccountPageExist() 
	{
		try {
		return (Myaccountpge.isDisplayed());
		}
		catch (Exception e) 
		{
			return false;
		}
	}
	
	public void ClickLogout() 
	{
		btn_logout.click();
	}
	
}
