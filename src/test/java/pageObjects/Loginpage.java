package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Loginpage extends BasePage
{
	public Loginpage(WebDriver driver)
	{
		super(driver);
	}
	
	@FindBy(xpath = "//input[@name=\"email\"]")
	WebElement txt_email;
	@FindBy(xpath = "//input[@name=\"password\"]")
	WebElement txt_password;
	@FindBy (xpath = "//input[@value=\"Login\"]")
	WebElement btn_login;
	
	public void SetEmail(String email)
	{
		txt_email.sendKeys(email);	
	}
	
	public void SetPassword (String password)
	{
		txt_password.sendKeys(password);
	}
	
	public void ClickLoginbtn()
	{
		btn_login.click();
	}
}
