package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ProductDescriptionPage extends PageBase
{
		public ProductDescriptionPage(WebDriver driver)
		{
			super(driver);
		}
		
		@FindBy(xpath="//a[text()='Description']")
		WebElement ConfirmDescription;
		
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
		
}
