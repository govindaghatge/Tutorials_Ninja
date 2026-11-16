package testBase;

import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;


public class BaseTest 
{
	public static WebDriver driver;
	public Properties p;
	public Logger logger;
	
	    @BeforeClass
		@Parameters({"os","browser"})
		public void Setup(String os, String br) throws IOException   
		{
		     FileReader  File  = new FileReader(".//src/test/resources/Config.properties");
		     p = new Properties();
		     p.load(File);
		     
		     logger = LogManager.getLogger(this.getClass());
		     
		     switch(br.toLowerCase())
		     {
		      case "chrome": driver = new ChromeDriver(); break;
		      case "firefox": driver = new FirefoxDriver(); break;
		      case "edge": driver = new EdgeDriver(); break;
		      default : System.out.println("Invalid browser name.."); return;
		     }
		     
		     driver.manage().deleteAllCookies();
		     driver.manage().window().maximize();
		     driver.get(p.getProperty("weburl"));
		     driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		}
	    
	    @AfterClass
	    public void tearDown()
	    {
	    	driver.quit();
	    }
}
