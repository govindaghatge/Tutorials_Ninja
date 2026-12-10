package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import pageObjects.SearchResultPage;
import testBase.BaseTest;

public class Validate_working_of_Search_functionality extends BaseTest
{
		@Test(priority=0)
		public void TC_Search_001_Search_inputbox_is_present_if_user_is_not_logged_In() throws InterruptedException
		{
			try
			{
				logger.info("** Test Started **");
				
				HomePage hp = new HomePage(driver);
				boolean SearchBox = hp.SearchBar();
				
				if(SearchBox=true)
				{
					Assert.assertTrue(true);
				}
				else
				{
					Assert.assertTrue(false);
				}
							
			}
			catch(Exception e)
			{
				Assert.fail("An exception occurred: " + e.getMessage());
			}
			
			finally
			{
				logger.info("** Finished SearchBoxVisibility Test **");
			}
			Thread.sleep(2000);
		}
		
		@Test(priority=1)
		public void TC_Search_002_Search_inputbox_is_present_if_user_is_logged_In() throws InterruptedException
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

				lp.SetEmail(p.getProperty("email"));
				lp.SetPassword(p.getProperty("password"));
				lp.ClickLoginBtn();
				
				MyAccountPage mp = new MyAccountPage(driver);
				boolean SearchBox = mp.SearchBar();
			
				if(SearchBox=true)
				{
					mp.ClickLogout();
					Assert.assertTrue(true);
				}
				else
				{
					Assert.assertTrue(false);
				}
							
			}
			catch(Exception e)
			{
				Assert.fail("An exception occurred: " + e.getMessage());
			}
			
			finally
			{
				logger.info("** Finished SearchBoxVisibility Test **");
			}
			Thread.sleep(2000);
		}	
			
		@Test(priority=2)
			public void TC_Search_007_Search_with_blank_input() throws InterruptedException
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

					lp.SetEmail(p.getProperty("email"));
					lp.SetPassword(p.getProperty("password"));
					lp.ClickLoginBtn();
					
					MyAccountPage mp = new MyAccountPage(driver);
					mp.EnterSearchInput(p.getProperty("product1"));
					mp.ClickSearchIcon();
					
					SearchResultPage srp = new SearchResultPage(driver);
					String ConfirmMsg = srp.ConfirmNoProductDisplaying();
					
					if(ConfirmMsg.equalsIgnoreCase("There is no product that matches the search criteria."))
					{
						srp.ClickMyAccount();
						srp.ClickLogout();
						Assert.assertTrue(true);
					}
					else
					{
						Assert.assertTrue(false);
					}
					
				}
				catch(Exception e)
				{
					Assert.fail("An exception occurred: " + e.getMessage());
				}
				
				finally
				{
					logger.info("** Finished blank input search Test **");
				}
				Thread.sleep(2000);
		}
		
		@Test(priority=3)
		public void TC_Search_008_Search_with_product_name() throws InterruptedException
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

				lp.SetEmail(p.getProperty("email"));
				lp.SetPassword(p.getProperty("password"));
				lp.ClickLoginBtn();
				
				MyAccountPage mp = new MyAccountPage(driver);
				mp.EnterSearchInput(p.getProperty("product3"));
				mp.ClickSearchIcon();
				
				SearchResultPage srp = new SearchResultPage(driver);
				String ConfirmMsg = srp.ProductName();
				
				if(ConfirmMsg.equalsIgnoreCase("iphone"))
				{
					srp.ClickMyAccount();
					srp.ClickLogout();
					Assert.assertTrue(true);
				}
				else
				{
					Assert.assertTrue(false);
				}
				
			}
			catch(Exception e)
			{
				Assert.fail("An exception occurred: " + e.getMessage());
			}
			
			finally
			{
				logger.info("** Finished product_name search Test **");
			}
			Thread.sleep(2000);
		}	
		
		@Test(priority=4)
		public void TC_Search_009_Search_with_uppercase_product_name() throws InterruptedException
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

				lp.SetEmail(p.getProperty("email"));
				lp.SetPassword(p.getProperty("password"));
				lp.ClickLoginBtn();
				
				MyAccountPage mp = new MyAccountPage(driver);
				mp.EnterSearchInput(p.getProperty("product4"));
				mp.ClickSearchIcon();
				
				SearchResultPage srp = new SearchResultPage(driver);
				String ConfirmMsg = srp.ProductName();
				
				if(ConfirmMsg.equalsIgnoreCase("MacBook"))
				{
					srp.ClickMyAccount();
					srp.ClickLogout();
					Assert.assertTrue(true);
				}
				else
				{
					Assert.assertTrue(false);
				}
				
			}
			catch(Exception e)
			{
				Assert.fail("An exception occurred: " + e.getMessage());
			}
			
			finally
			{
				logger.info("** Finished product_name search Test **");
			}
			Thread.sleep(2000);
		}	
		
		@Test(priority=5)
		public void TC_Search_009_Search_with_lowercase_product_name() throws InterruptedException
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

				lp.SetEmail(p.getProperty("email"));
				lp.SetPassword(p.getProperty("password"));
				lp.ClickLoginBtn();
				
				MyAccountPage mp = new MyAccountPage(driver);
				mp.EnterSearchInput(p.getProperty("product5"));
				mp.ClickSearchIcon();
				
				SearchResultPage srp = new SearchResultPage(driver);
				String ConfirmMsg = srp.ProductName();
				
				if(ConfirmMsg.equalsIgnoreCase("MacBook"))
				{
					srp.ClickMyAccount();
					srp.ClickLogout();
					Assert.assertTrue(true);
				}
				else
				{
					Assert.assertTrue(false);
				}
				
			}
			catch(Exception e)
			{
				Assert.fail("An exception occurred: " + e.getMessage());
			}
			
			finally
			{
				logger.info("** Finished product_name search Test **");
			}
			Thread.sleep(2000);
		}	
		
		//@Test(priority=6)
		public void TC_Search_015_Search_with_keyword() throws InterruptedException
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

				lp.SetEmail(p.getProperty("email"));
				lp.SetPassword(p.getProperty("password"));
				lp.ClickLoginBtn();
				
				MyAccountPage mp = new MyAccountPage(driver);
				mp.EnterSearchInput(p.getProperty("product6"));
				mp.ClickSearchIcon();
				
				SearchResultPage srp = new SearchResultPage(driver);
				String ConfirmMsg = srp.ProductName();
				
				if(ConfirmMsg.contains("MacBook"))
				{
					srp.ClickMyAccount();
					srp.ClickLogout();
					Assert.assertTrue(true);
				}
				else
				{
					Assert.assertTrue(false);
				}
				
			}
			catch(Exception e)
			{
				Assert.fail("An exception occurred: " + e.getMessage());
			}
			
			finally
			{
				logger.info("** Finished product_name search Test **");
			}
			Thread.sleep(2000);
		}	
}
