package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import testBase.BaseTest;

public class Validate_working_of_Login_page_functionality extends BaseTest
{
	    @Test(priority=1)
		public void TC_Login_007_Verify_login_with_Email_and_Password_field_blank()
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

				lp.EnterMail(p.getProperty("email1"));
				lp.EnterPassword(p.getProperty("password1"));
				lp.ClickLoginBtn();
				
				String confirmation_message = lp.ConfirmMsg2();

				logger.info("** Verifying confirmation message **");
				Assert.assertEquals(confirmation_message, "Warning: No match for E-Mail Address and/or Password.");
				logger.info("** Test has been passed **");

			}
			
			catch (Exception e)
			{
				Assert.fail();
				e.getMessage();
				logger.info("** Test has been failed **");
			}
			finally
			{
				 logger.info("** Test has been completed **"); 	
			}
		}
	    
	    @Test(priority=2)
	    public void TC_Login_008_Verify_Login_with_invalid_email_and_valid_password()
	    {
	    	try {
	    		logger.info("** Test Started **");
				
				HomePage hp = new HomePage(driver);
				
				logger.info("** Clicking My Account **");
				hp.ClickMyAccount();
				
				logger.info("** Clicking Login **");
				hp.ClickLogin();
				
				LoginPage lp = new LoginPage(driver);

				lp.EnterMail(p.getProperty("email2"));
				lp.EnterPassword(p.getProperty("password2"));
				lp.ClickLoginBtn();
				
				String confirmation_message = lp.ConfirmMsg2();

				logger.info("** Verifying confirmation message **");
				Assert.assertEquals(confirmation_message, "Warning: No match for E-Mail Address and/or Password.");
				logger.info("** Test has been passed **");
	    	}
	    	
	    	catch (Exception e)
			{
				Assert.fail();
				e.getMessage();
				logger.info("** Test has been failed **");
			}
			finally
			{
				 logger.info("** Test has been completed **"); 	
			}
	    }
	    
	    @Test(priority=3)
	    public void TC_Login_009_Verify_Login_with_valid_email_and_invalid_password()
	    {
	    	try {
	    		logger.info("** Test Started **");
	    		
				HomePage hp = new HomePage(driver);
				
				logger.info("** Clicking My Account **");
				hp.ClickMyAccount();
				
				logger.info("** Clicking Login **");
				hp.ClickLogin();
				
				LoginPage lp = new LoginPage(driver);

				lp.EnterMail(p.getProperty("email3"));
				lp.EnterPassword(p.getProperty("password3"));
				lp.ClickLoginBtn();
				
				String confirmation_message = lp.ConfirmMsg2();

				logger.info("** Verifying confirmation message **");
				Assert.assertEquals(confirmation_message, "Warning: No match for E-Mail Address and/or Password.");
				logger.info("** Test has been passed **");
	    	}
	    	
	    	catch (Exception e)
			{
				Assert.fail();
				e.getMessage();
				logger.info("** Test has been failed **");
			}
			finally
			{
				 logger.info("** Test has been completed **"); 	
			}
	    		
	    }
	    
	    @Test(priority=4)
	    public void TC_Login_010_Verify_Login_with_invalid_email_and_invalid_password()
	    {
	    	try {
	    		logger.info("** Test Started **");
	    		
				HomePage hp = new HomePage(driver);
				
				logger.info("** Clicking My Account **");
				hp.ClickMyAccount();
				
				logger.info("** Clicking Login **");
				hp.ClickLogin();
				
				LoginPage lp = new LoginPage(driver);

				lp.EnterMail(p.getProperty("email4"));
				lp.EnterPassword(p.getProperty("password4"));
				lp.ClickLoginBtn();
				
				String confirmation_message = lp.ConfirmMsg2();

				logger.info("** Verifying confirmation message **");
				Assert.assertEquals(confirmation_message, "Warning: No match for E-Mail Address and/or Password.");
				logger.info("** Test has been passed **");
	    	}
	    	
	    	catch (Exception e)
			{
				Assert.fail();
				e.getMessage();
				logger.info("** Test has been failed **");
			}
			finally
			{
				 logger.info("** Test has been completed **"); 	
			}
	    }
	    
	    @Test(priority=5)
	    public void TC_Login_011_Verify_Login_with_valid_email_and_valid_password()
	    {
	    	try {
	    		logger.info("** Test Started **");
	    		
				HomePage hp = new HomePage(driver);
				
				logger.info("** Clicking My Account **");
				hp.ClickMyAccount();
				
				logger.info("** Clicking Login **");
				hp.ClickLogin();
				
				LoginPage lp = new LoginPage(driver);

				lp.EnterMail(p.getProperty("email5"));
				lp.EnterPassword(p.getProperty("password5"));
				lp.ClickLoginBtn();
				
				String confirmation_message = lp.ConfirmMsg();

				logger.info("** Verifying confirmation message **");
				Assert.assertEquals(confirmation_message, "My Account");
				logger.info("** Test has been passed **");
	    	}
	    	
	    	catch (Exception e)
			{
				Assert.fail();
				e.getMessage();
				logger.info("** Test has been failed **");
			}
			finally
			{
				 logger.info("** Test has been completed **"); 	
			}
	    }
}
