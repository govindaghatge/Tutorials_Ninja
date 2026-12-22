package pageObjects;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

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
      
      @FindBy(xpath="//a[text()='Register']")
      WebElement ClkRegister;
      
      @FindBy(xpath="//div[@id='search']")
      WebElement SearchPresence;
      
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

      
      public void ClickRegister()
      {
    	  ClkRegister.click();
      }
      
      public void ClickLogin()
      {
          WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

          By searchInput = By.xpath("//a[text()='Login']");

          WebElement element = wait.until(
              ExpectedConditions.refreshed(
                  ExpectedConditions.visibilityOfElementLocated(searchInput)
              )
          );

          element.click();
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
      
}

