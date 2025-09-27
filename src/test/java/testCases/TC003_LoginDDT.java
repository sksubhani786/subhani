package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.Homepage;
import pageObjects.Loginpage;
import pageObjects.MyAccountPage;
import testBase.Baseclass;
import utilities.DataProviders;

public class TC003_LoginDDT extends Baseclass 
{
	
    @Test(dataProvider = "logindata",  dataProviderClass = DataProviders.class, groups= "DataDriven")
	public void verify_loginDDT(String email, String password, String exp) 
	{
    	logger.info("******** starting TC003_LoginDDT *******");
    	try {
	      Homepage hp= new Homepage(driver);
		  hp.clickmyaccount();
		  hp.clicklogin();
		  Loginpage lp= new Loginpage(driver);
		  lp.SetEmail(email);
		  lp.SetPassword(password);
		  lp.ClickLoginbtn();
		  MyAccountPage myacp= new MyAccountPage(driver);
		  boolean myacupage = myacp.isMyAccountPageExist();
		  
		  if (exp.equalsIgnoreCase("valid")) 
		  {
			  if(myacupage==true) 
			  {
			  myacp.ClickLogout();
			  Assert.assertTrue(true);
			  }
			  else 
			  {
				Assert.assertTrue(false);  
			  }
		  }
		  if (exp.equalsIgnoreCase("invalid")) 
		  {
			if(myacupage==true) 
			{
				myacp.ClickLogout();
				Assert.assertTrue(false);
			}
			else 
			{
				Assert.assertTrue(true);	
			}
		  }
    	}
    	catch (Exception e) 
    	{
			Assert.fail();
		}
    	logger.info("******** finshied TC003_LoginDDT *******");
	}
}
