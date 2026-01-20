package com.crm.Listeners;

import java.io.File;
import java.io.IOException;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;
import org.testng.internal.annotations.IListeners;
import org.testng.reporters.FailedReporter;

import com.crm.BaseClass.BaseClass;

import javaUtility.GenerateDynamicData;

public class ListenersWithScreenshot extends BaseClass implements ITestListener{
	@Override
	public void onTestStart(ITestResult result) {
		String name = result.getMethod().getMethodName();
		Reporter.log(name+": is onTestStart",true);
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		String name = result.getMethod().getMethodName();
		Reporter.log(name+": onTestSuccess",true);
	}

	@Override
	public void onTestFailure(ITestResult result) {
		String name = result.getMethod().getMethodName();
		Reporter.log(name+": onTestFailure",true);
		TakesScreenshot ts=(TakesScreenshot)driver;
		 File from = ts.getScreenshotAs(OutputType.FILE);
		 File to = new File(".\\src\\test\\resources\\ScreenShot" + GenerateDynamicData.dynamicName(name) + ".png");
       

		 try {
			FileHandler.copy(from, to);
		} catch (IOException e) {
			 e.printStackTrace();
		}
		 
		 Reporter.log(name+"Screenshot taken Successfully",true);
		
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		String name = result.getMethod().getMethodName();
		Reporter.log(name+": onTestSkipped",true);
	}

	@Override
	public void onStart(ITestContext context) {
		
		Reporter.log("onTestStart",true);
	}

	@Override
	public void onFinish(ITestContext context) {
		Reporter.log("onFinish",true);
	}

	
	

}
