package com.comcast.crm.contacttest;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Iterator;
import java.util.Properties;
import java.util.Random;
import java.util.Set;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import com.comcast.crm.generic.fileutility.ExcelUtility;
import com.comcast.crm.generic.fileutility.FileUtility;
import com.comcast.crm.generic.webdriverutility.JavaUtility;
import com.comcast.crm.generic.webdriverutility.WebDriverUtility;

public class CreateContactWithOrgTest {
	public static void main(String[] args) throws IOException {
		//create object
		FileUtility fLib=new FileUtility();
		ExcelUtility eLib=new ExcelUtility();
		JavaUtility jLib=new JavaUtility();
		WebDriverUtility wLib=new WebDriverUtility();
		
		
		String BROWSER  =fLib.getDataFromPropertiesFile("browser");
		String URL      = fLib.getDataFromPropertiesFile("url");
		String USERNAME =fLib.getDataFromPropertiesFile("username");
		String PASSWORD =fLib.getDataFromPropertiesFile("password");

	
		// read test script data from excel file

		String orgName = eLib.getDataFromExcel("contact", 7, 2)+jLib.getRandomNumber() ;
		String ContactLastName = eLib.getDataFromExcel("contact", 7, 3);
		
		
		WebDriver driver = null;

		if (BROWSER.equals("chrome")) {
			driver = new ChromeDriver();
		} else if (BROWSER.equals("firefox")) {
			driver = new FirefoxDriver();
		} else if (BROWSER.equals("edge")) {
			driver = new EdgeDriver();
		} else {
			driver = new ChromeDriver();

		}

		// step 1:login to app
		wLib.waitForPageToLoad(driver);
		
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get(URL);

		driver.findElement(By.name("user_name")).sendKeys(USERNAME);
		driver.findElement(By.name("user_password")).sendKeys(PASSWORD);
		driver.findElement(By.id("submitButton")).click();

		// step 2:navigate to organisation module
		driver.findElement(By.linkText("Organizations")).click();

		// step 3:click on "create Organisation" button
		driver.findElement(By.xpath("//img[@title='Create Organization...']")).click();

		// step 4:enter all the details and create new organisation
		driver.findElement(By.name("accountname")).sendKeys(orgName);
		driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();

		// verify header phone number info Expected Result
		String headerInfo = driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText();
		if (headerInfo.contains(orgName)) {
			System.out.println(orgName + "is created==PASS");
		} else {
			System.out.println(orgName + "is not created==FAIL");
		}

		// step 5:navigate to contact module
		driver.findElement(By.linkText("Contacts")).click();

		// step 6:click on "create contact" button
		driver.findElement(By.xpath("//img[@title='Create Contact...']")).click();

		// step 7:enter all the details and create new organisation
		driver.findElement(By.name("lastname")).sendKeys(ContactLastName);
		driver.findElement(By.xpath("//input[@name='account_name']/following-sibling::img")).click();

		// switch to child window
		wLib.switchToTabOnURL(driver, "module=Accounts");
		
//		Set<String> set = driver.getWindowHandles();
//		Iterator<String> it = set.iterator();
//
//		while (it.hasNext()) {
//			String windowID = it.next();
//			driver.switchTo().window(windowID);
//
//			// how to capture title of the page
//			String actUrl = driver.getCurrentUrl();
//			if (actUrl.contains("module=Accounts")) {
//				break;
//			}
//		}

		driver.findElement(By.name("search_text")).sendKeys(orgName);
		driver.findElement(By.name("search")).click();
		// driver.findElement(By.xpath("//a[text()='FaceBook_304']"));
		driver.findElement(By.xpath("//a[text()='" + orgName + "']")).click();// here orgName is dynamic

		// switch to parent window
		wLib.switchToTabOnURL(driver, "Contacts&action");
		
//		Set<String> set1 = driver.getWindowHandles();
//		Iterator<String> it1 = set1.iterator();
//
//		while (it1.hasNext()) {
//			String windowID = it1.next();
//			driver.switchTo().window(windowID);
//
//			// how to capture title of the page
//			String actUrl = driver.getCurrentUrl();
//			if (actUrl.contains("Contacts&action")) {
//				break;
//			}
//		}

		driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();

		// verify header phone number info expected result
		headerInfo = driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText();
		if (headerInfo.contains(ContactLastName)) {
			System.out.println(ContactLastName + "is created==PASS");
		} else {
			System.out.println(ContactLastName + "is not created==FAIL");
		}

		// verify header orgName info Expected Result
		String actOrgName = driver.findElement(By.id("mouseArea_Organization Name")).getText();
		System.out.println(actOrgName);
		if (actOrgName.trim().equals(orgName)) {
			System.out.println(orgName + "is created==PASS");
		} else {
			System.out.println(orgName + "is not created==FAIL");
		}
		driver.quit();
	}
}