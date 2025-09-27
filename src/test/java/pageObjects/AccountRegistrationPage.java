package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AccountRegistrationPage extends BasePage
{

 public AccountRegistrationPage(WebDriver driver)	
 {
	super(driver); 
 }
	
	@FindBy(xpath = "//input[@name=\"firstname\"]")
	WebElement txt_firstname;
	@FindBy(xpath = "//input[@name=\"lastname\"]")
	WebElement txt_lastname;
	@FindBy(xpath = "//input[@name=\"email\"]")
	WebElement txt_email;
	@FindBy(xpath = "//input[@name=\"telephone\"]")
	WebElement txt_telephone;
	@FindBy(xpath = "//input[@name=\"password\"]")
	WebElement txt_password;
	@FindBy(xpath = "//input[@name=\"confirm\"]")
	WebElement txt_passwordconfirm;
	@FindBy(xpath = "//input[@type=\"checkbox\"]")
	WebElement chkbox;
	@FindBy(xpath = "//input[@type=\"submit\"]")
	WebElement clickbtncontinue;
	@FindBy(xpath = "//h1[text()=\"Your Account Has Been Created!\"]")
	WebElement msgconformation;
	
	public void setUsername(String fname) 
	{
		txt_firstname.sendKeys(fname);
	}
	public void setLastname(String lname) 
	{
		txt_lastname.sendKeys(lname);
	}
	public void setEmail(String email) 
	{
		txt_email.sendKeys(email);	
	}
	public void setTelephone(String phone) 
	{
		txt_telephone.sendKeys(phone);
	}
	public void setPassword(String pwd) 
	{
		txt_password.sendKeys(pwd);
	}
	public void setConfirmPassword(String pwd) 
	{
		txt_passwordconfirm.sendKeys(pwd);
	}
	public void Clickchkbox() 
	{
		chkbox.click();
	}
	public void ClickContinue() 
	{
		clickbtncontinue.click();
	}
	public String getconfirmationmsg()
	{
		try {
			return (msgconformation.getText());
		} catch (Exception e) {
			return(e.getMessage());
		}
		
	}
	
	
	
}
