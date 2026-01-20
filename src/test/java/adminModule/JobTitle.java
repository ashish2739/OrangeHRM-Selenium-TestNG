package adminModule;

import static org.testng.Assert.assertTrue;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.crm.BaseClass.BaseClass;
import com.crm.Pom.AdminPom;
import com.crm.Pom.HomePagePom;

@Listeners(com.crm.Listeners.ListenersWithScreenshot.class)
public class JobTitle extends BaseClass{

	@Test
	public void AddJobTitile() throws Exception {
		
		HomePagePom db = new HomePagePom(driver);
		db.admin_tab().click();
		AdminPom ad = new AdminPom(driver);
		ad.jobBtn().click();
		ad.jobTitlesBtn().click();
		ad.addBtn().click();
		String title = com.crm.FileUtility.ReadFromExcel.readSingleFromExcel(3, 1, "Sheet3");
		String desc = com.crm.FileUtility.ReadFromExcel.readSingleFromExcel(1, 2, "Sheet3");
		String note = com.crm.FileUtility.ReadFromExcel.readSingleFromExcel(1, 3, "Sheet3");
		ad.jobTitles().sendKeys(title);
		ad.jobDescription().sendKeys(desc);
//		ad.jobSpecification().sendKeys("");
		ad.jobNote().sendKeys(note);
		ad.saveBtnJob().click();
		WebElement find = driver.findElement(By.xpath("//div[text()='"+title+"']"));
		assertTrue(find.isDisplayed(), "Job Title is Not Added");
		Reporter.log("Job Title is Added", true);
		
		
		
		
	}
}