package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends PageBase
{
      public HomePage(WebDriver driver)
      {
    	  super(driver);
      }
      
      @FindBy(xpath="//span[text()='My Account']")
      WebElement ClkMyAccount;
      
      @FindBy(xpath="//a[text()='Login']")
      WebElement ClkLogin;
      
      public void ClickMyAccount()
      {
    	  ClkMyAccount.click();
      }
      
      public void ClickLogin()
      {
    	  ClkLogin.click();
      }
}
