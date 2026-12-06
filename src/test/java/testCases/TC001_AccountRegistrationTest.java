package testCases;



import org.testng.Assert;

import org.testng.annotations.Test;



import pageObjects.AccountResgistrationPage;
import pageObjects.HomePage;

public class TC001_AccountRegistrationTest extends BaseClass{
	
	
	@Test(groups={"Regression","Master"})
	public void verfify_account_registration()
	{
		
		logger.info("Starting TC001_AccountRegistrationTest");
		try{
		HomePage hp=new HomePage(driver);
		hp.clickMyAccount();
		
		logger.info("clicked on Myacccount link");
		
		hp.clickRegister();
		logger.info("clicked on Register link");
		
		AccountResgistrationPage rg= new AccountResgistrationPage(driver);
		
		logger.info("Providing customer details....");
		rg.setFirstName(randomString().toUpperCase());
		rg.setLastName(randomString().toUpperCase());
		rg.setEmail(randomString()+"@gmail.com");
		rg.setTele(randomNumber());
		
		String pwd=randomAlphaNumeric();
		rg.setPassword(pwd);
		rg.setConfirmpass(pwd);
		
		rg.setPolicy();
		rg.setContinue();
		
		logger.info("Validating expected message");
		String confmsg=rg.getConfirmationMsg();
		
		if(confmsg.equals("Your Account Has Been Created!"))
		{
		Assert.assertTrue(True);
		}
		else {
			logger.error("Test Failed");
			logger.debug("Debug logs");
			Assert.assertTrue(False);
		}
		}
		catch(Exception e)
		{
			
			Assert.fail();
		}
		
		logger.info("finished...");
	
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
