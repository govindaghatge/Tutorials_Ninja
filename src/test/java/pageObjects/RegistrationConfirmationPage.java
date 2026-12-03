package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class RegistrationConfirmationPage extends PageBase
{
       public RegistrationConfirmationPage(WebDriver driver)
       {
    	   super(driver);
       }
       
       @FindBy(xpath="//div[@id='content']//h1")
       WebElement ConfirmMsg;
       
       @FindBy(xpath="(//a[text()='Logout'])[2]")
	   WebElement ClkLogout;
       
       public boolean getRegistrationConfirmation()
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
