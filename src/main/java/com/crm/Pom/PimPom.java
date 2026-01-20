package com.crm.Pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PimPom {
	
	
public PimPom(WebDriver driver) {
	PageFactory.initElements(driver, this);
	
}	

@FindBy(xpath = "//span[text()='PIM']")
private WebElement pimMenu;

@FindBy(xpath = "//a[text()='Employee List']")
private WebElement employeeList;

@FindBy(xpath = "//button[@class='oxd-button oxd-button--medium oxd-button--secondary']")
private WebElement addButton;

@FindBy(name = "firstName")
private WebElement firstName;

@FindBy(name = "middleName")
private WebElement middleName;

@FindBy(name = "lastName")
private WebElement lastName;

@FindBy(xpath = "//button[@class='oxd-button oxd-button--medium oxd-button--secondary orangehrm-left-space' and @type='submit']")
private WebElement saveButton;



@FindBy(xpath = "(//input[@placeholder='Type for hints...'])[1]")
private WebElement searchEmpName;

@FindBy(xpath = "//button[text()=' Search ']")
private WebElement searchButton;






public WebElement pimMenu() {
    
	return pimMenu;
}

public WebElement employeeList() {
    
	return employeeList;
}

public WebElement addButton() {
    
	return addButton;
}

public WebElement firstName() {
    
	return firstName;
}

public WebElement middleName() {
    
	return middleName;
}

public WebElement lastName() {
    
	return lastName;
}

public WebElement saveButton() {
    
	return saveButton;
}

public WebElement searchEmpName() {
    
	return searchEmpName;
}

public WebElement searchButton() {
	
	return searchButton;
}







}
