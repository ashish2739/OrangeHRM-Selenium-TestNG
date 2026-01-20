package com.crm.Pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AdminPom {
	
	public AdminPom( WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath = "//button[@class='oxd-button oxd-button--medium oxd-button--secondary']")
	private WebElement add_button;
	
	@FindBy(xpath = "//div[@class='oxd-select-wrapper']")
	private WebElement user_Role;
	
	@FindBy(xpath = "(//div[@class='oxd-select-wrapper'])[2]")
	private WebElement status;
	
	@FindBy(xpath = "//input[@placeholder='Type for hints...']")
	private WebElement emp_name;
	
	@FindBy(xpath="(//input[@class='oxd-input oxd-input--active' and @autocomplete='off'])[1]")
	private WebElement username;
	
	@FindBy(xpath = "(//input[@type='password'])[1]")
	private WebElement password;
	
	@FindBy(xpath = "(//input[@type='password'])[2]")
	private WebElement confirm_pass;
	
	@FindBy(xpath = "//button[@class='oxd-button oxd-button--medium oxd-button--secondary orangehrm-left-space']")
	private WebElement save_button;
	
	@FindBy(xpath = "//button[@class='oxd-button oxd-button--medium oxd-button--ghost']")
	private WebElement cancel_button;
	
	 @FindBy(xpath = "//span[contains(text(),'Job')]")
	    private WebElement jobBtn;
	    
	    @FindBy(linkText = "Job Titles")
	    private WebElement jobTitlesBtn;
	    
	    @FindBy(xpath = "//button[@type='button' and text()=' Add ']")
	    private WebElement addBtn;
	    
	    @FindBy(xpath = "//div[@class='oxd-form-row']/div/div/input")
	    private WebElement jobTitles;
	    
	    @FindBy(xpath = "(//div[@class='oxd-form-row']/div/div/textarea)[1]")
	    private WebElement jobDescription;
	    
	    @FindBy(xpath = "(//div[@class='oxd-form-row']/div/div/textarea)[2]")
	    private WebElement jobNote;
	    
	    @FindBy(xpath = "//div[@class='oxd-form-row']/div/div/div/div")
	    private WebElement jobSpecification;
	    
	    @FindBy(xpath = "//button[@type='submit' and text()=' Save ']")
	    private WebElement saveBtnJob;
	    
	
	public WebElement add_button() {
		return add_button;
	}
	public WebElement user_Role() {
		return user_Role;
	}
	public WebElement status() {
		return status;
	}
	public WebElement emp_name() {
		return emp_name;
	}
	public WebElement username() {
		return username;
	}
	public WebElement password() {
		return password;
	}
	public WebElement confirmPass() {
		return confirm_pass;
	}
	public WebElement save_button() {
		return save_button;
	}
	public WebElement cancel_button() {
		return cancel_button;
	}
	
    public WebElement jobBtn() {
    	return jobBtn;
    }
    
    public WebElement jobTitlesBtn() {
    	return jobTitlesBtn;
    }
    
    public WebElement jobTitles() {
    	return jobTitles;
    }
    
    public WebElement addBtn() {
    	return addBtn;
    }
    
    public WebElement jobDescription() {
    	return jobDescription;
    }
    
    public WebElement jobNote() {
    	return jobNote;
    }
    
    public WebElement jobSpecification() {
    	return jobSpecification;
    }
    
    public WebElement saveBtnJob() {
    	return saveBtnJob;
    }
}
