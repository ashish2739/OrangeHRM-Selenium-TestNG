package com.crm.FileUtility;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReadFromExcel {
public static String readFromExcel(String path,int row , int cell, String sheet) throws EncryptedDocumentException, IOException {
		
		FileInputStream fis=new FileInputStream(path);
		Workbook wb = WorkbookFactory.create(fis);
		Sheet sh = wb.getSheet(sheet);
		String data = sh.getRow(row).getCell(cell).toString();
		return data;
		
		
	}

   public static String readSingleFromExcel(int row , int cell, String sheet) throws EncryptedDocumentException, IOException {
	
	FileInputStream fis=new FileInputStream(".\\src\\test\\resources\\OrangeHRM.xlsx");
	Workbook wb = WorkbookFactory.create(fis);
	Sheet sh = wb.getSheet(sheet);
	String data = sh.getRow(row).getCell(cell).toString();
	return data;
	
	
}
}
