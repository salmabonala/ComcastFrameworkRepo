package com.comcast.crm.contacttest;

import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.comcast.crm.generic.fileutility.ExcelUtility;

public class FlipKartUsingDataProviders {
	@Test(dataProvider = "getData")
	public void flipKartUsingDataProviders(String productType, String productName, String price) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://www.flipkart.com/");
		
		
		driver.findElement(By.xpath("//input[@name='q']")).sendKeys(productType, Keys.ENTER);
        String x=("//div[text()='"+productName+"']/..//descendant::div/../following-sibling::div/div/div/div[@class='Nx9bqj _4b5DiR']");
        String p = driver.findElement(By.xpath(x)).getText();
		System.out.println(p);
		driver.quit();
	}

	@DataProvider
	public Object[][] getData() throws EncryptedDocumentException, IOException {
		ExcelUtility eLib=new ExcelUtility();
		int rowCount=eLib.getRowCount("flipkart");
		Object[][] objArr = new Object[rowCount][2];
		
		
		for(int i=0; i<rowCount; i++) {
		objArr[i][0] = eLib.getDataFromExcel("productType", i+1, 0);
		objArr[i][1] =eLib.getDataFromExcel("productName", i+1, 1);
		objArr[i][2]=eLib.getDataFromExcel("price", i+1, 2);
		}
		return objArr;
	}
}

