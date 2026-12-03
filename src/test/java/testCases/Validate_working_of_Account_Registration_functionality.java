package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.RegistrationConfirmationPage;
import pageObjects.RegistrationPage;
import testBase.BaseTest;

public class Validate_working_of_Account_Registration_functionality extends BaseTest
{
	@Test(dataProvider="RegistrationData", dataProviderClass=utilities.DataProviders.class)
	public void VerifyRegistrationTest(String FirstName, String LastName, String email, String Telephone, String password, String Password_Confirm, String exp_result) throws InterruptedException
	{
		try 
		{
			logger.info("** Test Started **");
			
			HomePage hp = new HomePage(driver);
			
			logger.info("** Clicking My Account **");
			hp.ClickMyAccount();
			
			logger.info("** Clicking Register **");
			hp.ClickRegister();

			RegistrationPage Rp = new RegistrationPage(driver);
			Rp.SetFirstName(FirstName);
			Rp.SetLastName(LastName);
			Rp.SetEmail(email);
			Rp.SetTelephone(Telephone);
			Rp.SetPassword(password);
			Rp.SetConfirmPassword(Password_Confirm);
			Rp.ClickNewsletter();
			Rp.ClickCheckbox();
			Rp.ClickContinueBtn();
			
			RegistrationConfirmationPage Rcp = new RegistrationConfirmationPage(driver);
			boolean targetPage = Rcp.getRegistrationConfirmation();
			
			if(exp_result.equalsIgnoreCase("Valid"))
			{
				if(targetPage==true)
				{
					Rcp.ClickLogout();
					Assert.assertTrue(true);
				}
				else
				{
				Assert.assertTrue(false);
				}
			}
			
			if(exp_result.equalsIgnoreCase("Invalid"))
			{
				if(targetPage==true)
				{
					Rcp.ClickLogout();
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
			Assert.fail("An exception occurred: " + e.getMessage());
		}
		
		finally
		{
			logger.info("** Finished Login Test **");
		}
		Thread.sleep(3000);
	}
}
