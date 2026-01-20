package com.crm.BaseClass;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

import com.crm.Pom.HomePagePom;
import com.crm.Pom.LoginPom;

import fileUtility.ReadFiles;


public class BaseClass {
	
//		public static void main(String[] args) throws IOException {
//			preCondition();
//			login();
//			logout();
//			postcondition();
//		}
		
		public static WebDriver driver=null;
		@BeforeClass
	    public static void preCondition() throws IOException {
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
			    }
		 @BeforeMethod
	    public static void login() throws IOException {
			String username = ReadFiles.readFromProperty("username");
			String password=ReadFiles.readFromProperty("password");
			LoginPom log=new LoginPom(driver);
	    	log.username().sendKeys(username);
	    	log.password().sendKeys(password);
	    	log.loginButton().click();
	    	
	    }
	    @AfterMethod
	    public static void logout() {
	    	HomePagePom home=new HomePagePom(driver);
	    	home.profileicon().click();
	    	home.logout().click();
	    	
	    }
	    @AfterClass
	    public static void postCondition() {
	    	driver.quit();
	    	
	    }
			 
		
		}
		
	    
		



