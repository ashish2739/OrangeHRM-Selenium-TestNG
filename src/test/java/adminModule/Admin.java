package adminModule;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.Keys;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.crm.BaseClass.BaseClass;
import com.crm.FileUtility.ReadFromExcel;
import com.crm.Pom.AdminPom;
import com.crm.Pom.HomePagePom;

import javaUtility.GenerateDynamicData;
@Listeners(com.crm.Listeners.ListenersWithScreenshot.class)
public class Admin extends BaseClass {
	@Test
	public void tc_001() throws EncryptedDocumentException, IOException {
	
	HomePagePom home=new HomePagePom(driver);
	home.admin_tab().click();
	AdminPom ad=new AdminPom(driver);
	ad.add_button().click();
	Actions act=new Actions(driver);
	act.click(ad.user_Role()).keyDown(Keys.ARROW_DOWN).keyDown(Keys.ENTER).perform();
	act.click(ad.status()).keyDown(Keys.ARROW_DOWN).keyDown(Keys.ENTER).perform();
	String username = GenerateDynamicData.dynamicName(ReadFromExcel.readSingleFromExcel(1, 4, "Sheet1"));
	ad.username().sendKeys(username);
	String emp_name = ReadFromExcel.readSingleFromExcel(1, 3, "Sheet1");
	ad.emp_name().sendKeys(emp_name);
	String pass = ReadFromExcel.readSingleFromExcel(1, 2, "Sheet1");
	ad.password().sendKeys(pass);
	ad.confirmPass().sendKeys(pass);
	ad.save_button();
	}
			

}
