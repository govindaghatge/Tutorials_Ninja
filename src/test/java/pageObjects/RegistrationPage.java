package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class RegistrationPage extends PageBase
{
	 public RegistrationPage(WebDriver driver)
	 {
		 super(driver);
	 }
	 
	 @FindBy(xpath="//input[@id='input-firstname']")
	 WebElement txt_FirstName;
	 
	 @FindBy(xpath="//input[@id='input-lastname']")
	 WebElement txt_LastName;
	 
	 @FindBy(xpath="//input[@id='input-email']")
	 WebElement txt_Email;
	 
	 @FindBy(xpath="//input[@id='input-telephone']")
	 WebElement txt_Telephone;
	 
	 @FindBy(xpath="//input[@id='input-password']")
	 WebElement txt_password;
	 
	 @FindBy(xpath="//input[@id='input-confirm']")
	 WebElement txt_confirmpassword;
	 
	 @FindBy(xpath="//label[@class='radio-inline'][text()='Yes']")
	 WebElement ClkNewsletter;
	 
	 @FindBy(xpath="//input[@type='checkbox']")
	 WebElement ClkCheckbox;
	 
	 @FindBy(xpath="//input[@class='btn btn-primary']")
	 WebElement ClkContinueBtn;
	 
	 @FindBy(xpath="//div//h1[text()='Register Account']")
	 WebElement ConfirmationMsg;
	 
	 public void SetFirstName(String Fname)
	 {
		 txt_FirstName.sendKeys(Fname);
	 }
	 
	 public void SetLastName(String Lname)
	 {
		 txt_LastName.sendKeys(Lname);
	 }
	 
	 public void SetEmail(String Email)
	 {
		 txt_Email.sendKeys(Email);
	 }
	 
	 public void SetTelephone(String Telephone)
	 {
		 txt_Telephone.sendKeys(Telephone);
	 }
	 
	 public void SetPassword(String password)
	 {
		 txt_password.sendKeys(password);
	 }
	 
	 public void SetConfirmPassword(String confirmpassword)
	 {
		 txt_confirmpassword.sendKeys(confirmpassword);
	 }
	 
	 public void ClickNewsletter()
	 {
		 ClkNewsletter.click();
	 }
	 
	 public void ClickCheckbox()
	 {
		 ClkCheckbox.click();
	 }
	 
	 public void ClickContinueBtn()
	 {
		 ClkContinueBtn.click();
	 }
	 
	 public boolean OnRegistrationPageConfirmation()
	 {
	   try
	   {
		   return (ConfirmationMsg.isDisplayed());
	   }
	   catch(Exception e)
	   {
		 return false;   
	   }
	 }
	 
}
