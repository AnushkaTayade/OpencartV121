package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import utilities.DataProviders;

public class TC003_LoginDDT extends BaseClass{
	
	@Test(dataProvider="LoginData",dataProviderClass=DataProviders.class,groups="Data")  //getting data provider from different class
	public void verify_loginDDT(String email,String pwd, String exp)
	{
		logger.info("strated TC003");
	try {	
		//HomePage
	HomePage hp=new HomePage(driver);
	hp.clickMyAccount();
	hp.clickLogin();
	
	//Login 
	LoginPage lp=new LoginPage(driver);
	lp.setEmail();
	lp.setPassword();
	lp.clickLogin();
	
	//MY Account
	
	MyAccountPage macc=new MyAccountPage(driver);
	boolean targetPage=macc.isMyAccountPageExists();
	
	if(exp.equalsIgnoreCase("Valid"))
	{
		if(targetPage==true)
		{
			Assert.assertTrue(true);
			macc.clickLogout();
		}
		else
		{
			Assert.assertTrue(false);
		}
	}
	else
	{
		if(targetPage==true) {
			
			macc.clickLogout();
			Assert.assertTrue(false);
		}
		else
		{
			Assert.assertTrue(true);
		}
	}
	
  }
catch(Exception e)
	{
	Assert.fail();
	}
	
	logger.info("finished TC003");
	}

}
