package pageObjects;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ProductDescriptionPage extends PageBase
{
		public ProductDescriptionPage(WebDriver driver)
		{
			super(driver);
		}
		
		@FindBy(xpath="//a[text()='Description']")
		WebElement ConfirmDescription;
		
		@FindBy(xpath="//div//h1[text()='MacBook']")
		WebElement ProductName;
		
		@FindBy(xpath="(//ul[@class='list-unstyled'])[8]")
		WebElement ProductDetails;
		
		@FindBy(xpath="//ul[@class='list-unstyled']//h2")
		WebElement ProductPrice;
		
		@FindBy(xpath="//span[text()='My Account']")
	    WebElement ClkMyAccount;
				
		@FindBy(xpath="//a[text()='Logout']")
		WebElement ClkLogout;
		
		@FindBy(xpath="(//div//button[@class='btn btn-default'])[1]")
		WebElement CheckWishlistIcon;
		 
		@FindBy(xpath="(//div//button[@class='btn btn-default'])[1]")
		WebElement ClkWishlistIcon;
		
		@FindBy(xpath="//div[@class='alert alert-success alert-dismissible']")
		WebElement ConfirmWishlistAdded;
		
		@FindBy(xpath="(//div//button[@class='btn btn-default'])[2]")
		WebElement CheckproductcomparisionIcon;
		
		@FindBy(xpath="(//div//button[@class='btn btn-default'])[2]")
		WebElement ClkproductcomparisionIcon;
		
		@FindBy(xpath="//div[@class='alert alert-success alert-dismissible']")
		WebElement ConfirmProdComparison;
		
		@FindBy(xpath="//input[@id='input-quantity']")
		WebElement Checkprodqunatityinputbox;
		
		@FindBy(xpath="//button[@id='button-cart']")
		WebElement ChkAddtoCartbtn;
		
		@FindBy(xpath="//button[@id='button-cart']")
		WebElement ClkAddtoCartbtn;
		
		@FindBy(xpath="//div[@class='alert alert-success alert-dismissible']")
		WebElement ConfirmProdAddedToCart;
		
		@FindBy(xpath="//a[contains(text(),'reviews')]")
		WebElement ClkReviews;
		
		@FindBy(xpath="//div[@id='review']//p")
		WebElement ChkReviewscontent;
		
		@FindBy(xpath="//a[text()='Write a review']")
		WebElement ClkWriteReview;
		
		@FindBy(xpath="//form[@id='form-review']//h2")
		WebElement ChkReviewform;
		
		@FindBy(xpath="//input[@name='name']")
		WebElement txtName;
		
		@FindBy(xpath="//textarea[@name='text']")
		WebElement txtReview;
		
		@FindBy(xpath="(//div[@class='col-sm-12']//input)[5]")
		WebElement SelRating;
		
		@FindBy(xpath="//button[@id='button-review']")
		WebElement ClkContinueBtn;
		
		@FindBy(xpath="//div[@class='alert alert-success alert-dismissible']")
		WebElement ConfirmReviewformSubmission;
		
		public boolean ConfirmDescriptionText()
		  {
			   try
			   {
			     return ConfirmDescription.isDisplayed();
			   }
			   catch(Exception e)
			   {
				 return false;   
			   }
		  }
		 
		 public String ProductName()
			{
				try
				   {
				     return ProductName.getText();
				   }
				   catch(Exception e)
				   {
					 return e.getMessage();   
				   }
			}
		 
		 public boolean GetProductDetails()
		  {
			   try
			   {
			     return ProductDetails.isDisplayed();
			   }
			   catch(Exception e)
			   {
				 return false;   
			   }
		  }
		 
		 public String GetProductPrice()
		 {
			   try
			   {
			     return ProductPrice.getText();
			   }
			   catch(Exception e)
			   {
				 return e.getMessage();   
			   }
		}
		 
		 public void ClickMyAccount()
	      {
	          WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

	          By searchInput = By.xpath("//span[text()='My Account']");

	          WebElement element = wait.until(
	              ExpectedConditions.refreshed(
	                  ExpectedConditions.visibilityOfElementLocated(searchInput)
	              )
	          );

	          element.click();
	      }
		 
		 public void ClickLogout()
		 {
			 ClkLogout.click();
		 }
		 
		 public boolean ConfirmWishlistFeature()
		  {
			   try
			   {
			     return CheckWishlistIcon.isDisplayed();
			   }
			   catch(Exception e)
			   {
				 return false;   
			   }
		  }
		 
		 public void ClickWishlistIcon()
		 {
			 ClkWishlistIcon.click();
		 }
		 
		 public String GetWishlistAddedMsg()
		 {
			   try
			   {
			     return ConfirmWishlistAdded.getText();
			   }
			   catch(Exception e)
			   {
				 return e.getMessage();   
			   }
		} 
		 
		 public boolean ConfirmproductcomparisionFeature()
		  {
			   try
			   {
			     return CheckproductcomparisionIcon.isDisplayed();
			   }
			   catch(Exception e)
			   {
				 return false;   
			   }
		  }
		 
		 public void ClickproductcomparisionIcon()
		 {
			 ClkproductcomparisionIcon.click();
		 }
		 
		 public String GetProdComparisonMsg()
		 {
			   try
			   {
			     return ConfirmProdComparison.getText();
			   }
			   catch(Exception e)
			   {
				 return e.getMessage();   
			   }
		} 
		 
		 public boolean Getprodqunatityinputbox()
		  {
			   try
			   {
			     return Checkprodqunatityinputbox.isDisplayed();
			   }
			   catch(Exception e)
			   {
				 return false;   
			   }
		  }
		 
		 public boolean CheckAddtoCartbtn()
		  {
			   try
			   {
			     return ChkAddtoCartbtn.isDisplayed();
			   }
			   catch(Exception e)
			   {
				 return false;   
			   }
		  }
		 
		 public void ClickAddtoCartbtn()
		 {
			 ClkAddtoCartbtn.click();
		 }
		 
		 public String GetProdAddToCartMsg()
		 {
			   try
			   {
			     return ConfirmProdAddedToCart.getText();
			   }
			   catch(Exception e)
			   {
				 return e.getMessage();   
			   }
		 } 
		 
		 public void ClickReviews()
		 {
			 ClkReviews.click();
		 }
		  
		 public boolean GetReviewscontent()
		  {
			   try
			   {
			     return ChkReviewscontent.isDisplayed();
			   }
			   catch(Exception e)
			   {
				 return false;   
			   }
		  }
		 
		 public boolean GetReviewform()
		  {
			   try
			   {
			     return ChkReviewform.isDisplayed();
			   }
			   catch(Exception e)
			   {
				 return false;   
			   }
		  }
		  
		 public void ClickWriteReviews()
		 {
			 ClkWriteReview.click();
		 }
		 
		  public boolean GetWriteReviewsForm()
		  {
			   try
			   {
			     return ChkReviewform.isDisplayed();
			   }
			   catch(Exception e)
			   {
				 return false;   
			   }
		  }
		  
		  public void SetName(String FormName)
		  {
			  txtName.sendKeys(FormName);
		  }
		  
		  public void SetReview(String FormReview)
		  {
			  txtReview.sendKeys(FormReview);
		  }
		  
		  public void SelectRating()
			 {
			  SelRating.click();
			 }
		  
		  public void ClickContinueBtn()
			 {
			  ClkContinueBtn.click();
			 }
		  
		  public String GetReviewformMsg()
			 {
				   try
				   {
				     return ConfirmReviewformSubmission.getText();
				   }
				   catch(Exception e)
				   {
					 return e.getMessage();   
				   }
			 } 
			 
}
