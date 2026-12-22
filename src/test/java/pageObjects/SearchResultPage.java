package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class SearchResultPage extends PageBase
{
		public SearchResultPage(WebDriver driver)
		{
			super(driver);
		}
		
		@FindBy(xpath="//div[@class='product-thumb']//h4//a")
		WebElement ConfirmProductName;
		
		@FindBy(xpath="//p[text()='There is no product that matches the search criteria.']")
		WebElement ConfirmNoProduct;
		
		@FindBy(xpath="//span[text()='My Account']")
	    WebElement ClkMyAccount;
		
		@FindBy(xpath="//a[text()='Logout']")
		WebElement ClkLogout;
		
		@FindBy(xpath="(//div[@class='caption']//h4//a)[1]")
		WebElement ClkProductName;
		
		public void ClickOnProductName()
		{
			ClkProductName.click();
		}
		
		public String ProductName()
		{
			try
			   {
			     return ConfirmProductName.getText();
			   }
			   catch(Exception e)
			   {
				 return e.getMessage();   
			   }
		}
		
		public String ConfirmNoProductDisplaying()
		{
			try
			   {
			     return ConfirmNoProduct.getText();
			   }
			   catch(Exception e)
			   {
				 return e.getMessage();   
			   }
		}
		
		public void ClickMyAccount()
	    {
	    	  ClkMyAccount.click();
	    }
		
		public void ClickLogout()
		 {
			 ClkLogout.click();
		 }
}
