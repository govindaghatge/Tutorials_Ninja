package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseTest;

public class Validate_working_of_Login_page_functionalityDDT extends BaseTest
{
		@Test(dataProvider="LoginData", dataProviderClass=utilities.DataProviders.class)
		public void VerifyLoginTest(String email, String password, String exp)
		{
			try 
			{
				logger.info("** Test Started **");
				
				HomePage hp = new HomePage(driver);
				
				logger.info("** Clicking My Account **");
				hp.ClickMyAccount();
				
				logger.info("** Clicking Login **");
				hp.ClickLogin();
				
				LoginPage lp = new LoginPage(driver);

				lp.SetEmail(email);
				lp.SetPassword(password);
				lp.ClickLoginBtn();
				
				MyAccountPage mp = new MyAccountPage(driver);
				boolean targetPage = mp.getLoginConfirmation();
				
				if(exp.equalsIgnoreCase("Valid"))
				{
					if(targetPage==true)
					{
						mp.ClickLogout();
						Assert.assertTrue(true);
					}
					else
					{
					Assert.assertTrue(false);
					}
				}
				
				if(exp.equalsIgnoreCase("Invalid"))
				{
					if(targetPage==true)
					{
						mp.ClickLogout();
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
		}
}
