package com.utilities;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.log4j.Logger;
import org.apache.log4j.PropertyConfigurator;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import com.Baseclass.Library;

public class excelutilities {
	
	private static Logger logger;
	static {
		logger = Logger.getLogger(excelutilities.class);
		PropertyConfigurator.configure("C:\\Users\\sachi\\eclipse-workspace\\FlipkartEndtoend\\src\\test\\resources\\property\\log4j.properties");
	}
	
	

	public String excelread(String sheet, int RowNumber, int CellNumber) throws IOException {
		File path= new File ("C:\\Users\\sachi\\eclipse-workspace\\FlipkartEndtoend\\src\\test\\resources\\TestData\\Flipkart_Data.xlsx");
		FileInputStream read = new FileInputStream(path);
		XSSFWorkbook book = new XSSFWorkbook(read);
		XSSFSheet sh = book.getSheet(sheet);
		XSSFRow row = sh.getRow(RowNumber);
		XSSFCell c = row.getCell(CellNumber);
		return c.getStringCellValue();
		
	
	}
	
	public void  excelwrite(String sheet, int RowNumber, int cellNumber, String text) throws IOException {
		File path1 = new File("C:\\Users\\sachi\\eclipse-workspace\\FlipkartEndtoend\\src\\test\\resources\\TestData\\Flipkart_Data.xlsx");
		FileInputStream read = new FileInputStream(path1);
		XSSFWorkbook book = new XSSFWorkbook(read);
	 Sheet sh = book.getSheet(sheet);
	 Row row = sh.getRow(RowNumber);
	 Cell c = row.createCell(cellNumber);
	 c.setCellValue(text);
	 FileOutputStream write = new FileOutputStream(path1);
	 book.write(write);
	 logger.info("************************ write in excel sheet *********************");
	 
		
		
		
	}
}
