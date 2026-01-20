package com.crm.Pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPom {
	
	public LoginPom(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath = "//p[@class='oxd-text oxd-text--p oxd-alert-content-text']")
	private WebElement loginError;
	@FindBy(xpath = "//input[@name='username']")
	private WebElement username;
	
	@FindBy(xpath = "//input[@name='password']")
	private WebElement password;
	
	@FindBy(xpath = "//button[@class='oxd-button oxd-button--medium oxd-button--main orangehrm-login-button']")
	private WebElement logIn_Button;
	
	@FindBy(xpath = "(//span[contains(@class,'oxd-text oxd-text--span oxd-input-field-error-message oxd-input-group__message')])[1]")
	private WebElement requiredErr;
	
	@FindBy(xpath = "//p[contains(@class,'oxd-text oxd-text--p orangehrm-login-forgot-header')]")
	private WebElement forgot_pass;
	
	
	
	public WebElement username() {
		return username;
	}
	public WebElement password() {
		return password;
	}
	public WebElement loginButton() {
		return logIn_Button;
	}
	public WebElement loginError() {
		return loginError;
	}
	public WebElement requirederr() {
		return requiredErr;
	}
	
	public WebElement forgotpass() {
		return forgot_pass;
	}
	

}
