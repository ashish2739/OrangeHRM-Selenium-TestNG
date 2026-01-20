package pimModule;

import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;

import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.crm.BaseClass.BaseClass;
import com.crm.FileUtility.ReadFromExcel;
import com.crm.Pom.PimPom;
@Listeners(com.crm.Listeners.ListenersWithScreenshot.class)
public class Usercreation extends BaseClass {
	
	@Test
	public void tc002() throws EncryptedDocumentException, IOException {
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(15));
	PimPom pim=new PimPom(driver);
	pim.pimMenu().click();
	pim.addButton().click();
	String firstname = ReadFromExcel.readSingleFromExcel(2, 1, "Sheet2");
	pim.firstName().sendKeys(firstname);
	
	String middleName = ReadFromExcel.readSingleFromExcel(2, 2, "Sheet2");
	pim.middleName().sendKeys(middleName);
	
	String lastName = ReadFromExcel.readSingleFromExcel(2, 3, "Sheet2");
	pim.lastName().sendKeys(lastName);
	wait.until(ExpectedConditions.visibilityOf(pim.saveButton()));
	pim.saveButton().click();
	
	pim.pimMenu().click();
//	List<WebElement> records = driver.findElements(By.xpath("//div[@class='data' and text()='"+firstname+" "+middleName+"']"));
//	System.out.println(records.size());                        
//	assertTrue(records.size()>0,"not added");
	
	pim.searchEmpName().sendKeys(firstname+" "+middleName+" "+lastName);
	pim.searchButton().click();
	WebElement recordfoundtext = driver.findElement(By.xpath("//span[@class='oxd-text oxd-text--span']"));
	wait.until(ExpectedConditions.visibilityOf(recordfoundtext));
	List<WebElement> checkFound = driver.findElements(By.xpath("//div[contains(@class,'oxd-table-card')]"));
//	System.out.println(checkFound.size());
//	for (WebElement element : checkFound) {
//	    System.out.println(element.getText());
//	}

	assertTrue(checkFound.size()>0,"record not found Emp not added");
	System.out.println("record found employee added successfully");
	
	
	
	}
}
