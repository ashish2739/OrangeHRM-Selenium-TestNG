package com.crm.Pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePagePom {
	public HomePagePom(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath = "(//a[@class='oxd-main-menu-item' ])[1]")
	private WebElement admin_tab;
	
	@FindBy(className="oxd-userdropdown-tab")
	private WebElement profile_icon;
	
	@FindBy(xpath = "//a[text()='Logout']")
	private WebElement logout;
	
	@FindBy(xpath = "//h6[text()='Dashboard']")
	private WebElement dashBoardHeader;
	
	
	 public WebElement profileicon() {
	    	return profile_icon;
	    }
	    
	    public WebElement dashBoardHeader() {
	    	return dashBoardHeader;
	    }
	    
	    public WebElement logout() {
	    	return logout;
	    }
	    public WebElement admin_tab() {
	    	return admin_tab;
	    }
	

}
