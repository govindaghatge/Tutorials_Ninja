package pageObjects;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class MyAccountPage extends PageBase
{
		public MyAccountPage(WebDriver driver)
		{
			super(driver);
		}
		
		 @FindBy(xpath="//h2[text()='My Account']")
		 WebElement ConfirmMsg;
		 
		 @FindBy(xpath="(//a[text()='Logout'])[2]")
		 WebElement ClkLogout;
		 
		 @FindBy(xpath="//div[@id='search']")
	     WebElement SearchPresence;
		 
		 @FindBy(xpath="//input[@type='text']")
		 WebElement txtSearchInput;
		 
		 @FindBy(xpath="//span[@class='input-group-btn']")
		 WebElement Clkicon;
		 
		 public boolean getLoginConfirmation()
		 {
		   try
		   {
			   return (ConfirmMsg.isDisplayed());
		   }
		   catch(Exception e)
		   {
			 return false;   
		   }
		 }
		 
		 public void ClickLogout()
		 {
			 ClkLogout.click();
		 }
		 
		 public boolean SearchBar()
		  {
			   try
			   {
			     return SearchPresence.isDisplayed();
			   }
			   catch(Exception e)
			   {
				 return false;   
			   }
		  }
		 
		 public void EnterSearchInput(String product)
		 {
		     WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

		     By searchInput = By.xpath("//input[@type='text']");

		     WebElement element = wait.until(
		         ExpectedConditions.refreshed(
		             ExpectedConditions.visibilityOfElementLocated(searchInput)
		         )
		     );

		     element.sendKeys(product);
		 }
		 
		 public void ClickSearchIcon()
		 {
			 Clkicon.click();
		 }
	      
}
