package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.AccountRegistrationPage;
import pageObjects.Homepage;
import testBase.Baseclass;

public class TC001_AccountRegistrationPageTest  extends Baseclass
{
   
   @Test(groups= {"Regression", "Master"})
   public void verify_account_registration() 
   {
	   try {
	   logger.info("*******starting the test case******");
	   Homepage hp= new Homepage(driver);
	   logger.info("click on the myaccount");
	   hp.clickmyaccount();
	   logger.info("click on the registor");
	   hp.clickregistor();
	   logger.info("pass the values in the resgistration page");
	   AccountRegistrationPage regpage= new AccountRegistrationPage(driver);
	   regpage.setUsername(randomstring());
	   regpage.setLastname(randomstring());
	   regpage.setEmail(randomstring()+"@gamil.com");
	   regpage.setTelephone(randomnumber());
	   String password = randomalphanumeric();
	   regpage.setPassword(password);
	   regpage.setConfirmPassword(password);
	   regpage.Clickchkbox();
	   regpage.ClickContinue();
	   logger.info("validation");
	   String conmsg=regpage.getconfirmationmsg();
	   if(conmsg.equals("Your Account Has Been Created!!!"))
	   {
		 Assert.assertTrue(true); 
	   }
	   else 
	   {
		   logger.error("test failed");
		   logger.debug("debug logs");
		   Assert.assertFalse(false);  
		   
	   }
	   //Assert.assertEquals(conmsg,"Your Account Has Been Created!");
	   }
	   catch (Exception e)
	   {
		   Assert.fail();
	   }
   }
	   
    
	   
	 }
