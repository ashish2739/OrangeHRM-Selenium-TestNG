package com.crm.FileUtility;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Iterator;
import java.util.Properties;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.testng.annotations.Parameters;

public class ReadFiles {
//	public static void main(String[] args) throws IOException {
////		System.out.println(readFromProperty("username"));
////		System.out.println(readFromProperty("password"));
////		System.out.println(readMultipleFromExcel("src\\\\test\\\\resources\\\\OrangeHRM.xlsx", "Sheet1"));
//		String[][] ar=readMultipleFromExcel("src\\test\\resources\\OrangeHRM.xlsx", "Sheet1");
//		for (int i = 0; i < ar.length; i++) {
//			for (int j = 0; j < ar[0].length; j++) {
//				System.out.println(ar[i][j]);
//			}
//		}
//	}
	
	public static String readFromProperty(String key) throws IOException {
		Properties prop=new Properties();
		FileInputStream fis=new FileInputStream(".\\src\\test\\resources\\configuration.properties");
		prop.load(fis);
		String data = prop.getProperty(key);
		return data;
	}
	
	

	
	public static String readFromExcel(String path,int row , int cell, String sheet) throws EncryptedDocumentException, IOException {
		
		FileInputStream fis=new FileInputStream(path);
		Workbook wb = WorkbookFactory.create(fis);
		Sheet sh = wb.getSheet(sheet);
		String data = sh.getRow(row).getCell(cell).toString();
		return data;
		
		
	}
	
public static String[][] readMultipleFromExcel(String path, String sheet) throws EncryptedDocumentException, IOException {
		
		FileInputStream fis=new FileInputStream(path);
		Workbook wb = WorkbookFactory.create(fis);
		Sheet sh = wb.getSheet(sheet);
		
		int rows = sh.getPhysicalNumberOfRows();
		int cell = sh.getRow(0).getPhysicalNumberOfCells();
		String[][] ar=new String[rows][cell];
		
		for (int i = 0; i < ar.length; i++) {
			for (int j = 0; j < ar[0].length; j++) {
				ar[i][j]=sh.getRow(i).getCell(j).toString();
			}
			
		}
		return ar;
		
		
	}
	
	

}
