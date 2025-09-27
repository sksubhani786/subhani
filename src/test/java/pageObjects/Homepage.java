package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Homepage extends BasePage
{
	
  public Homepage (WebDriver driver)
  {
	super(driver);  
  }
	
  @FindBy(linkText = "My Account")
  WebElement lnk_myaccount;
  @FindBy(linkText = "Register")
  WebElement lnk_registor;
  @FindBy(xpath = "//a[text()='Login']")
  WebElement link_login;
	
  public void clickmyaccount() 
  {
	  lnk_myaccount.click(); 
  }
  
  public void clickregistor() 
  {
	  lnk_registor.click(); 
  }
  public void clicklogin() 
  {
	  link_login.click(); 
  }
  
}
