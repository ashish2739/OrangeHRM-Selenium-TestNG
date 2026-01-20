package dashBoardModule;

import static org.testng.Assert.assertTrue;

import org.testng.annotations.Test;

import com.crm.BaseClass.BaseClass;
import com.crm.Pom.HomePagePom;


public class VerifyDashboard extends BaseClass {
	@Test
	public void tc0013() {
		HomePagePom home=new HomePagePom(driver);
		assertTrue(home.dashBoardHeader().isDisplayed(),"Dashboard is not enabled");
		System.out.println("Dashboard is enabled");
	
		
	}

}
