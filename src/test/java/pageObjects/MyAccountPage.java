package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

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
}
