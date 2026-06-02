package com.teck.healthcare.generic.excelutility;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.DataFormat;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.WebDriver;

public class ExcelUtility {

	public String getDataFromEXcel(String sheetname,int rownum,int cellnum) throws EncryptedDocumentException, IOException {
		
		FileInputStream fise= new FileInputStream("./TestData/HC_Testdata.xlsx");
		Workbook wb= WorkbookFactory.create(fise);
		String value=wb.getSheet(sheetname).getRow(rownum).getCell(cellnum).getStringCellValue();
		wb.close();
		return value;
	}
	
	public void setDataFromEXcel(String sheetname,int rownum,int cellnum) throws EncryptedDocumentException, IOException {
		
		FileInputStream fise= new FileInputStream("");
		Workbook wb= WorkbookFactory.create(fise);
		Sheet sh=wb.getSheet(sheetname);
		Row rw=sh.getRow(rownum);
		
		Cell cell=rw.getCell(cellnum);
		DataFormatter  formatter = new DataFormatter();
		String value=formatter.formatCellValue(cell);
		cell.setCellValue("true");
		
//		this makes file in writemood
		FileOutputStream fio= new FileOutputStream("");
		wb.write(fio);
		
		wb.close();
	}
	
	
	public int getRowCount(String sheetname) throws EncryptedDocumentException, IOException {
		
		FileInputStream fise= new FileInputStream("");
		Workbook wb= WorkbookFactory.create(fise);
		int rowcount=wb.getSheet(sheetname).getLastRowNum();
		wb.close();
		
		return rowcount;
		
	}
}
