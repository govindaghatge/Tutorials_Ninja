package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends PageBase
{
	 public LoginPage(WebDriver driver)
	 	{
		   super(driver);
	 	}
	 
	 @FindBy(xpath="//input[@name='email']")
	 WebElement Email;
	 
	 @FindBy(xpath="//input[@name='password']")
	 WebElement Password;
	 
	 @FindBy(xpath="//input[@type='submit']")
	 WebElement LoginButton;
	 
	 @FindBy(xpath="//div[text()='Warning: No match for E-Mail Address and/or Password.']")
	 WebElement ConfirmMsg2;
	 
	 public void SetEmail(String email)
	 {
		 Email.sendKeys(email);
	 }
	 
	 public void SetPassword(String password)
	 {
		 Password.sendKeys(password);
	 }
	 
	 public void ClickLoginBtn()
	 {
		 LoginButton.click();
	 }
	 
	 public String ConfirmMsg2()
	 {
	   try
	   {
		   return ConfirmMsg2.getText();
	   }
	   catch(Exception e)
	   {
		 return e.getMessage();   
	   }
	 }

	
}
