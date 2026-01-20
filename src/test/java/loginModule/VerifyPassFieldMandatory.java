package loginModule;

import static org.testng.Assert.assertTrue;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.crm.FileUtility.ReadFiles;
import com.crm.Pom.LoginPom;
@Listeners(com.crm.Listeners.ListenersWithScreenshot.class)
public class VerifyPassFieldMandatory {
	@Test
	public void tc011() throws IOException {
		WebDriver driver=null;
		 String browser=ReadFiles.readFromProperty("browser");
		 String url=ReadFiles.readFromProperty("url");
	      if (browser.equalsIgnoreCase("chrome")) {
	          driver = new ChromeDriver();
	      } else if (browser.equalsIgnoreCase("firefox")) {
	          driver = new FirefoxDriver();
	      } else if (browser.equalsIgnoreCase("edge")) {
	          driver = new EdgeDriver();
	      } else {
	          throw new RuntimeException("Invalid browser name");
	      }
	      
	      driver.manage().window().maximize();
	      driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	      driver.get(url);
	      String username = ReadFiles.readFromProperty("username");
//		  String password=ReadFiles.readFromProperty("password");
	      LoginPom log=new LoginPom(driver);
			log.username().sendKeys(username);
			log.loginButton().click();
			assertTrue(log.requirederr().isDisplayed(),"password not Mandatory");
			Reporter.log("password is Mandatory",true);
	        driver.quit();
		} 

}
