
package com.comcast.crm.generic.fileutility;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtility {
	public String getDataFromExcel(String sheetname, int rowNum, int celNum)
			throws EncryptedDocumentException, IOException {
		FileInputStream fis = new FileInputStream("./testData/testscript.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		String data = wb.getSheet(sheetname).getRow(rowNum).getCell(celNum).getStringCellValue();
		wb.close();
		return data;
	}

	public int getRowCount(String sheetname) throws EncryptedDocumentException, IOException {
		FileInputStream fis = new FileInputStream("./testData/testscript.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
//i want to return the row count of excel sheet being used this () will return integer
		int rowCount = wb.getSheet(sheetname).getLastRowNum();
		wb.close();
		return rowCount;

	}

//here string data is used what data i want to read in create cell i am specifying celnum
	public void setDataIntoExcel(String sheetname, int rowNum, int celNum, String data)
			throws EncryptedDocumentException, IOException {

		FileInputStream fis = new FileInputStream("./testData/testscript.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		wb.getSheet(sheetname).getRow(rowNum).createCell(celNum);
		FileOutputStream fos = new FileOutputStream("./testData/testscript.xlsx");
		wb.write(fos);
		wb.close();
	}
}
