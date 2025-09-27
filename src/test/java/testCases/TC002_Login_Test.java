package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.Homepage;
import pageObjects.Loginpage;
import pageObjects.MyAccountPage;
import testBase.Baseclass;

public class TC002_Login_Test extends Baseclass
{
	@Test(groups = {"Sanity","Master"})
  public void verify_login()
  {
	  try {
	  logger.info("*******starting the verify_login*****");
	  Homepage hp= new Homepage(driver);
	  hp.clickmyaccount();
	  hp.clicklogin();
	  Loginpage lp= new Loginpage(driver);
	  lp.SetEmail(p.getProperty("username"));
	  lp.SetPassword(p.getProperty("password"));
	  lp.ClickLoginbtn();
	  MyAccountPage myacp= new MyAccountPage(driver);
	  boolean myacupage = myacp.isMyAccountPageExist();
	  Assert.assertTrue(myacupage);//Assert.assertEquals(myacupage, true, "loginfailed");
	  }
	  catch (Exception e) 
	  {
	  Assert.fail();
	}
	  logger.info("********end the verify_login*****");
  }
}
