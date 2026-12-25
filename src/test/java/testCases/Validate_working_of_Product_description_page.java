package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import pageObjects.ProductDescriptionPage;
import pageObjects.SearchResultPage;
import testBase.BaseTest;

public class Validate_working_of_Product_description_page extends BaseTest
{
	    @Test(priority=0)
		public void TC_Pro_des_001_Verify_product_description_is_matching_with_searched_product() throws InterruptedException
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
				mp.EnterSearchInput(p.getProperty("product2"));
				mp.ClickSearchIcon();
				
				SearchResultPage srp = new SearchResultPage(driver);
				logger.info("** Clicking ProductName **");
				srp.ClickOnProductName();
				
				ProductDescriptionPage Pdp = new ProductDescriptionPage(driver);
				String ConfirmProductName = Pdp.ProductName();
				
				logger.info("** Verifying product description is matching with searched product **");
				if(ConfirmProductName.equalsIgnoreCase("MacBook"))
				{
					Assert.assertTrue(true);
					logger.info("** Test Passed **");
					Pdp.ClickMyAccount();
					Pdp.ClickLogout();
				}
				else
				{
					logger.info("** Test Failed **");
					Pdp.ClickMyAccount();
					Pdp.ClickLogout();
					Assert.assertTrue(false);
				}
			}
			catch(Exception e)
			{
				Assert.fail("An exception occurred: " + e.getMessage());
			}
			
			finally
			{
				logger.info("** Finished product description is matching with searched product Test **");
			}
			Thread.sleep(2000);
		}
	    
	    @Test(priority=1)
		public void TC_Pro_des_007_Verify_description_section_is_present_on_the_page() throws InterruptedException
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
				mp.EnterSearchInput(p.getProperty("product2"));
				mp.ClickSearchIcon();
				
				SearchResultPage srp = new SearchResultPage(driver);
				logger.info("** Clicking ProductName **");
				srp.ClickOnProductName();
				
				ProductDescriptionPage Pdp = new ProductDescriptionPage(driver);
				boolean ConfirmDescriptionPresent = Pdp.ConfirmDescriptionText();
				
				logger.info("** Verifying description section presence **");
				if(ConfirmDescriptionPresent==true)
				{
					Assert.assertTrue(true);
					logger.info("** Test Passed **");
					Pdp.ClickMyAccount();
					Pdp.ClickLogout();
				}
				else
				{
					logger.info("** Test Failed **");
					Pdp.ClickMyAccount();
					Pdp.ClickLogout();
					Assert.assertTrue(false);
				}
			}
			catch(Exception e)
			{
				Assert.fail("An exception occurred: " + e.getMessage());
			}
			
			finally
			{
				logger.info("** Finished product description is matching with searched product Test **");
			}
			Thread.sleep(2000);
		}
	    
	    @Test(priority=2)
		public void TC_Pro_des_009_Verify_product_name_details_pricing_on_page() throws InterruptedException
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
				mp.EnterSearchInput(p.getProperty("product2"));
				mp.ClickSearchIcon();
				
				SearchResultPage srp = new SearchResultPage(driver);
				logger.info("** Clicking ProductName **");
				srp.ClickOnProductName();
				
				ProductDescriptionPage Pdp = new ProductDescriptionPage(driver);
				
				String ConfirmProductName = Pdp.ProductName();
				
				logger.info("** Verifying product name displaying on Description Page **");
				if(ConfirmProductName.equalsIgnoreCase("MacBook"))
				{
					Assert.assertTrue(true);
					logger.info("** Product name displaying on page **");
				}
				else
				{
					logger.info("** Product name not displaying on page **");
					Assert.assertTrue(false);
				}
				
				boolean ConfirmProductdetails = Pdp.GetProductDetails();
				logger.info("** Verifying product details displaying on Description Page **");
				if(ConfirmProductdetails==true)
				{
					Assert.assertTrue(true);
					logger.info("** Product details displaying on page **");
				}
				else
				{
					logger.info("** Product details not displaying on page **");
					Assert.assertTrue(false);
				}
				
				String ConfirmProductPrice = Pdp.GetProductPrice();
				logger.info("** Verifying product pricing displaying on Description Page **");
				if(ConfirmProductPrice.equalsIgnoreCase("$602.00"))
				{
					Assert.assertTrue(true);
					logger.info("** Product pricing displaying on page **");
					logger.info("** Test Passed **");
					Pdp.ClickMyAccount();
					Pdp.ClickLogout();
					
				}
				else
				{
					logger.info("** Product pricing not displaying on page **");
					logger.info("** Test Failed **");
					Pdp.ClickMyAccount();
					Pdp.ClickLogout();
					Assert.assertTrue(false);
				}
			}
			catch(Exception e)
			{
				Assert.fail("An exception occurred: " + e.getMessage());
			}
			
			finally
			{
				logger.info("** Finished product description is matching with searched product Test **");
			}
			Thread.sleep(2000);
		}
	    
	    @Test(priority=3)
	    public void TC_Pro_des_010_Verify_Add_to_wishlist_option_is_present_on_page() throws InterruptedException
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
				mp.EnterSearchInput(p.getProperty("product2"));
				mp.ClickSearchIcon();
				
				SearchResultPage srp = new SearchResultPage(driver);
				logger.info("** Clicking ProductName **");
				srp.ClickOnProductName();
				
				ProductDescriptionPage Pdp = new ProductDescriptionPage(driver);
				
				boolean ConfirmWishlistFeature = Pdp.ConfirmWishlistFeature();
			    
				logger.info("** Verifying Wishlist feature displaying on Description Page **");
				if(ConfirmWishlistFeature==true)
				{
					Assert.assertTrue(true);
					logger.info("** Wishlist feature displaying on page **");
					logger.info("** Test Passed **");
					Pdp.ClickMyAccount();
					Pdp.ClickLogout();
				}
				else
				{
					logger.info("** Wishlist feature not displaying on page **");
					logger.info("** Test Failed **");
					Pdp.ClickMyAccount();
					Pdp.ClickLogout();
					Assert.assertTrue(false);
				}
			}
			catch(Exception e)
			{
				Assert.fail("An exception occurred: " + e.getMessage());
			}
			
			finally
			{
				logger.info("** Finished Add to wishlist option is present on page Test **");
			}
			Thread.sleep(2000);
		}
	    
	    @Test(priority=4)
	    public void TC_Pro_des_011_Verify_product_added_to_wishlist() throws InterruptedException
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
				mp.EnterSearchInput(p.getProperty("product2"));
				mp.ClickSearchIcon();
				
				SearchResultPage srp = new SearchResultPage(driver);
				logger.info("** Clicking ProductName **");
				srp.ClickOnProductName();
				
				ProductDescriptionPage Pdp = new ProductDescriptionPage(driver);
				Pdp.ClickWishlistIcon();
				
				String ConfirmProdWishlistAdded = Pdp.GetWishlistAddedMsg();
			    
				logger.info("** Verifying Product is added to Wishlist on Description Page **");
				if(ConfirmProdWishlistAdded.contains("Success: You have added MacBook to your wish list!"))
				{
					Assert.assertTrue(true);
					logger.info("** Product added to Wishlist **");
					logger.info("** Test Passed **");
					Pdp.ClickMyAccount();
					Pdp.ClickLogout();
				}
				else
				{
					logger.info("** Product is not added to Wishlist **");
					logger.info("** Test Failed **");
					Pdp.ClickMyAccount();
					Pdp.ClickLogout();
					Assert.assertTrue(false);
				}
			}
			catch(Exception e)
			{
				Assert.fail("An exception occurred: " + e.getMessage());
			}
			
			finally
			{
				logger.info("** Finished Add to wishlist option is present on page Test **");
			}
			Thread.sleep(2000);
		}
	    
	    @Test(priority=5)
	    public void TC_Pro_des_012_Verify_product_comparison_functionality_Present() throws InterruptedException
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
				mp.EnterSearchInput(p.getProperty("product2"));
				mp.ClickSearchIcon();
				
				SearchResultPage srp = new SearchResultPage(driver);
				logger.info("** Clicking ProductName **");
				srp.ClickOnProductName();
				
				ProductDescriptionPage Pdp = new ProductDescriptionPage(driver);
				Pdp.ClickWishlistIcon();
				
				boolean ConfirmProdComparison = Pdp.ConfirmproductcomparisionFeature();
			    
				logger.info("** Verifying product comparision Icon present on Description Page **");
				if(ConfirmProdComparison==true)
				{
					Assert.assertTrue(true);
					logger.info("** product comparision Icon present **");
					logger.info("** Test Passed **");
					Pdp.ClickMyAccount();
					Pdp.ClickLogout();
				}
				else
				{
					logger.info("** product comparision Icon is not present **");
					logger.info("** Test Failed **");
					Pdp.ClickMyAccount();
					Pdp.ClickLogout();
					Assert.assertTrue(false);
				}
			}
			catch(Exception e)
			{
				Assert.fail("An exception occurred: " + e.getMessage());
			}
			
			finally
			{
				logger.info("** Finished Add to wishlist option is present on page Test **");
			}
			Thread.sleep(2000);
		}
	    
	    @Test(priority=6)
	    public void TC_Pro_des_013_Verify_product_comparision_functionality_is_working_on_page() throws InterruptedException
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
				mp.EnterSearchInput(p.getProperty("product2"));
				mp.ClickSearchIcon();
				
				SearchResultPage srp = new SearchResultPage(driver);
				logger.info("** Clicking ProductName **");
				srp.ClickOnProductName();
				
				ProductDescriptionPage Pdp = new ProductDescriptionPage(driver);
				Pdp.ClickproductcomparisionIcon();
				
				String ConfirmProdComparisonMsg = Pdp.GetProdComparisonMsg();
			    
				logger.info("** Verifying product comparision functionality working on Description Page **");
				if(ConfirmProdComparisonMsg.contains("Success: You have added MacBook to your product comparison!"))
				{
					Assert.assertTrue(true);
					logger.info("** product comparision functionality working **");
					logger.info("** Test Passed **");
					Pdp.ClickMyAccount();
					Pdp.ClickLogout();
				}
				else
				{
					logger.info("** product comparision functionality is not working **");
					logger.info("** Test Failed **");
					Pdp.ClickMyAccount();
					Pdp.ClickLogout();
					Assert.assertTrue(false);
				}
			}
			catch(Exception e)
			{
				Assert.fail("An exception occurred: " + e.getMessage());
			}
			
			finally
			{
				logger.info("** Finished product comparision functionality working on page Test **");
			}
			Thread.sleep(2000);
		}
	    
	    @Test(priority=7)
	    public void TC_Pro_des_014_Verify_product_qunatity_inputbox_is_present_on_page() throws InterruptedException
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
				mp.EnterSearchInput(p.getProperty("product2"));
				mp.ClickSearchIcon();
				
				SearchResultPage srp = new SearchResultPage(driver);
				logger.info("** Clicking ProductName **");
				srp.ClickOnProductName();
				
				ProductDescriptionPage Pdp = new ProductDescriptionPage(driver);
				
				boolean Confirmprodqunatityinputbox = Pdp.Getprodqunatityinputbox();
			    
				logger.info("** Verifying product qunatity inputbox is present on Description Page **");
				if(Confirmprodqunatityinputbox==true)
				{
					Assert.assertTrue(true);
					logger.info("** product qunatity inputbox is present **");
					logger.info("** Test Passed **");
					Pdp.ClickMyAccount();
					Pdp.ClickLogout();
				}
				else
				{
					logger.info("** product qunatity inputbox is not present **");
					logger.info("** Test Failed **");
					Pdp.ClickMyAccount();
					Pdp.ClickLogout();
					Assert.assertTrue(false);
				}
			}
			catch(Exception e)
			{
				Assert.fail("An exception occurred: " + e.getMessage());
			}
			
			finally
			{
				logger.info("** Finished product qunatity inputbox is present on page Test **");
			}
			Thread.sleep(2000);
		}
	    
	    @Test(priority=8)
	    public void TC_Pro_des_016_Verify_Add_To_Cart_button_is_present_on_page() throws InterruptedException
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
				mp.EnterSearchInput(p.getProperty("product2"));
				mp.ClickSearchIcon();
				
				SearchResultPage srp = new SearchResultPage(driver);
				logger.info("** Clicking ProductName **");
				srp.ClickOnProductName();
				
				ProductDescriptionPage Pdp = new ProductDescriptionPage(driver);
				
				boolean ConfirmAddToCartBtn = Pdp.CheckAddtoCartbtn();
			    
				logger.info("** Verifying Add To Cart button is present on Description Page **");
				if(ConfirmAddToCartBtn==true)
				{
					Assert.assertTrue(true);
					logger.info("** Add To Cart button is present **");
					logger.info("** Test Passed **");
					Pdp.ClickMyAccount();
					Pdp.ClickLogout();
				}
				else
				{
					logger.info("** Add To Cart button is not present **");
					logger.info("** Test Failed **");
					Pdp.ClickMyAccount();
					Pdp.ClickLogout();
					Assert.assertTrue(false);
				}
			}
			catch(Exception e)
			{
				Assert.fail("An exception occurred: " + e.getMessage());
			}
			
			finally
			{
				logger.info("** Finished Add To Cart button is present on page Test **");
			}
			Thread.sleep(2000);
		}
	    
	    @Test(priority=9)
	    public void TC_Pro_des_017_Verify_Product_Added_To_Cart() throws InterruptedException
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
				mp.EnterSearchInput(p.getProperty("product2"));
				mp.ClickSearchIcon();
				
				SearchResultPage srp = new SearchResultPage(driver);
				logger.info("** Clicking ProductName **");
				srp.ClickOnProductName();
				
				ProductDescriptionPage Pdp = new ProductDescriptionPage(driver);
				
				Pdp.ClickAddtoCartbtn();
				
				String ConfirmProdAddedToCart = Pdp.GetProdAddToCartMsg();
			    
				logger.info("** Verifying Product Added To Cart on Description Page **");
				if(ConfirmProdAddedToCart.contains("Success: You have added MacBook to your shopping cart!"))
				{
					Assert.assertTrue(true);
					logger.info("** Product Added To Cart **");
					logger.info("** Test Passed **");
					Pdp.ClickMyAccount();
					Pdp.ClickLogout();
				}
				else
				{
					logger.info("** Product is not Added To Cart **");
					logger.info("** Test Failed **");
					Pdp.ClickMyAccount();
					Pdp.ClickLogout();
					Assert.assertTrue(false);
				}
			}
			catch(Exception e)
			{
				Assert.fail("An exception occurred: " + e.getMessage());
			}
			
			finally
			{
				logger.info("** Finished Product Added To Cart Test **");
			}
			Thread.sleep(2000);
		}
	    
	    @Test(priority=10)
	    public void TC_Pro_des_018_Verify_reviews_section_opening() throws InterruptedException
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
				mp.EnterSearchInput(p.getProperty("product2"));
				mp.ClickSearchIcon();
				
				SearchResultPage srp = new SearchResultPage(driver);
				logger.info("** Clicking ProductName **");
				srp.ClickOnProductName();
				
				ProductDescriptionPage Pdp = new ProductDescriptionPage(driver);
				
				Pdp.ClickReviews();
				
				boolean ConfirmReviewscontent = Pdp.GetReviewscontent();
			    
				logger.info("** Verifying reviews section opening on Description Page **");
				if(ConfirmReviewscontent==true)
				{
					Assert.assertTrue(true);
					logger.info("** reviews section opening **");
					logger.info("** Test Passed **");
					Pdp.ClickMyAccount();
					Pdp.ClickLogout();
				}
				else
				{
					logger.info("** reviews section not opening **");
					logger.info("** Test Failed **");
					Pdp.ClickMyAccount();
					Pdp.ClickLogout();
					Assert.assertTrue(false);
				}
			}
			catch(Exception e)
			{
				Assert.fail("An exception occurred: " + e.getMessage());
			}
			
			finally
			{
				logger.info("** Finished reviews section opening Test **");
			}
			Thread.sleep(2000);
		}
	    
	    @Test(priority=11)
	    public void TC_Pro_des_019_Verify_review_form_opening() throws InterruptedException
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
				mp.EnterSearchInput(p.getProperty("product2"));
				mp.ClickSearchIcon();
				
				SearchResultPage srp = new SearchResultPage(driver);
				logger.info("** Clicking ProductName **");
				srp.ClickOnProductName();
				
				ProductDescriptionPage Pdp = new ProductDescriptionPage(driver);
				
				Pdp.ClickWriteReviews();
				
				boolean ConfirmReviewscontent = Pdp.GetReviewform();
			    
				logger.info("** Verifying review form opening on Description Page **");
				if(ConfirmReviewscontent==true)
				{
					Assert.assertTrue(true);
					logger.info("** review form opening **");
					logger.info("** Test Passed **");
					Pdp.ClickMyAccount();
					Pdp.ClickLogout();
				}
				else
				{
					logger.info("** review form not opening **");
					logger.info("** Test Failed **");
					Pdp.ClickMyAccount();
					Pdp.ClickLogout();
					Assert.assertTrue(false);
				}
			}
			catch(Exception e)
			{
				Assert.fail("An exception occurred: " + e.getMessage());
			}
			
			finally
			{
				logger.info("** Finished reviews form opening Test **");
			}
			Thread.sleep(2000);
		}
        
	    @Test(priority=12)
	    public void TC_Pro_des_020_Verify_user_is_able_to_submit_review() throws InterruptedException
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
				mp.EnterSearchInput(p.getProperty("product2"));
				mp.ClickSearchIcon();
				
				SearchResultPage srp = new SearchResultPage(driver);
				logger.info("** Clicking ProductName **");
				srp.ClickOnProductName();
				
				ProductDescriptionPage Pdp = new ProductDescriptionPage(driver);
				
				Pdp.ClickWriteReviews();
				
				Pdp.SetName(p.getProperty("Name"));
				Pdp.SetReview(p.getProperty("Review"));
				Pdp.SelectRating();
			    Pdp.ClickContinueBtn();
				
			    String ConfirmReviewsformMsg = Pdp.GetReviewformMsg();
				logger.info("** Verifying review form submission on Description Page **");
				if(ConfirmReviewsformMsg.equalsIgnoreCase("Thank you for your review. It has been submitted to the webmaster for approval."))
				{
					Assert.assertTrue(true);
					logger.info("** review form submitted **");
					logger.info("** Test Passed **");
					Pdp.ClickMyAccount();
					Pdp.ClickLogout();
				}
				else
				{
					logger.info("** review form not submitted **");
					logger.info("** Test Failed **");
					Pdp.ClickMyAccount();
					Pdp.ClickLogout();
					Assert.assertTrue(false);
				}
			}
			catch(Exception e)
			{
				Assert.fail("An exception occurred: " + e.getMessage());
			}
			
			finally
			{
				logger.info("** Finished review form submission Test **");
			}
			Thread.sleep(2000);
		}

}

