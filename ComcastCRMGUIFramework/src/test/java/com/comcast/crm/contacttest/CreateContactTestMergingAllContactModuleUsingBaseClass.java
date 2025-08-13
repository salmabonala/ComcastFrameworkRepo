//package com.comcast.crm.contacttest;
//
//import java.io.FileInputStream;
//import java.io.IOException;
//import java.time.Duration;
//import java.util.Properties;
//import java.util.Random;
//
//import org.apache.poi.EncryptedDocumentException;
//import org.apache.poi.ss.usermodel.Row;
//import org.apache.poi.ss.usermodel.Sheet;
//import org.apache.poi.ss.usermodel.Workbook;
//import org.apache.poi.ss.usermodel.WorkbookFactory;
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.edge.EdgeDriver;
//import org.openqa.selenium.firefox.FirefoxDriver;
//import org.testng.annotations.Test;
//
//import com.comcast.crm.basetest.BaseClass;
//import com.comcast.crm.generic.fileutility.ExcelUtility;
//import com.comcast.crm.generic.fileutility.FileUtility;
//import com.comcast.crm.generic.webdriverutility.JavaUtility;
//import com.comcast.crm.objectrepositaryutility.ContactPage;
//import com.comcast.crm.objectrepositaryutility.CreateContactWithSupportDate;
//import com.comcast.crm.objectrepositaryutility.CreatingNewContactPage;
//import com.comcast.crm.objectrepositaryutility.CreatingNewOrganizationPage;
//import com.comcast.crm.objectrepositaryutility.HomePage;
//import com.comcast.crm.objectrepositaryutility.NewOrganizationInfoPage;
//import com.comcast.crm.objectrepositaryutility.OrganizationsPage;
//
//public class CreateContactTestMergingAllContactModuleUsingBaseClass extends BaseClass {
//	@Test
//	public void CreateContactTestUsingBaseClass() throws EncryptedDocumentException, IOException, InterruptedException {
//
//		// read test script data from excel file
//		String LastName = eLib.getDataFromExcel("contact", 1, 2) + jLib.getRandomNumber();
//
//		// step 2:navigate to contact module
//		HomePage hp = new HomePage(driver);
//		hp.getContactLink().click();
//
//		// step 3:click on "create contact" button
//		ContactPage cp=new ContactPage(driver);
//		cp.getCreateNewContactButton().click();
//		
//		
//		// step 4:enter all the details and create new contact
//		cp.getLastnamecontact().sendKeys(LastName);
//		cp.getContactsavebutton().click();
//		
//		
//		// verify header phone number info Expected Result
//		String actLastName = driver.findElement(By.id("dtlview_Last Name")).getText();
//		if (actLastName.equals(LastName)) {
//			System.out.println(LastName + " information is verified==PASS");
//		} else {
//			System.out.println(LastName + "information is not verified==FAIL");
//		}
//	}
//
//	
//	@Test
//	public void CreateContactWithSupportDateTest() throws EncryptedDocumentException, IOException {
//
//		// read test script data from excel file
//		String LastName = eLib.getDataFromExcel("contact", 4, 2) + jLib.getRandomNumber();
//        
//		// step 2:navigate to contact module
//		HomePage hp = new HomePage(driver);
//		hp.getContactLink().click();
//
//		// step 3:click on "create contact" button
//		ContactPage cp = new ContactPage(driver);
//		cp.getCreateNewContactButton().click();
//		cp.getLastnamecontact().sendKeys(LastName);
//		
//		// step 4:enter all the details and create new organisation
//		String endDate=jLib.getSystemDateYYYYDDMM();
//		String startDate=jLib.getRequiredDateYYYYDDMM(30);
//		
//		CreatingNewContactPage ccp=new CreatingNewContactPage(driver);
//		ccp.getCreatecontactlastname();
//		
//		driver.findElement(By.name("lastname")).sendKeys(LastName);
//		driver.findElement(By.name("support_start_date")).clear();
//		driver.findElement(By.name("support_start_date")).sendKeys(startDate);
//
//		driver.findElement(By.name("support_end_date")).clear();
//		driver.findElement(By.name("support_end_date")).sendKeys(endDate);
//
//		driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
//		
//		//verify start date from info
//		
//		String actStartDate = driver.findElement(By.id("dtlview_Support Start Date")).getText();
//		if (actStartDate.equals(startDate)) {
//			System.out.println(startDate + " information is verified==PASS");
//		} else {
//			System.out.println(startDate + "information is not verified==FAIL");
//		}
//
//		String actEndDate = driver.findElement(By.id("dtlview_Support End Date")).getText();
//		if (actEndDate.equals(endDate)) {
//			System.out.println(endDate + " information is verified==PASS");
//		} else {
//			System.out.println(endDate + "information is not verified==FAIL");
//		}
//
//	}
//	
//	
//	
//	@Test
//	public void CreateContactWithOrgTest() throws Throwable {
//		
//		// read test script data from excel file
//		String orgName = eLib.getDataFromExcel("contact", 7, 2)+jLib.getRandomNumber() ;
//		String ContactLastName = eLib.getDataFromExcel("contact", 7, 3);
//		
//		// step 2:navigate to organisation module
//		HomePage hp = new HomePage(driver);
//		hp.getOrgLink().click();
//
//		// step 3:click on "create Organisation" button
//		OrganizationsPage cnp = new OrganizationsPage(driver);
//		cnp.getCreateNewOrgBtn().click();
//		cnp.getOrganizationnametextfield().sendKeys(orgName);
//		cnp.getOrganizationsavebutton().click();
//		
//		// verify header phone number info Expected Result
//		String headerInfo = driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText();
//		if (headerInfo.contains(orgName)) {
//			System.out.println(orgName + "is created==PASS");
//		} else {
//			System.out.println(orgName + "is not created==FAIL");
//		}
//		
//		ContactPage cp=new ContactPage(driver);
//		cp.getContactlink().click();
//		cp.getCreateNewContactButton().click();
//		cp.getLastnamecontact().sendKeys(orgName);
//		cp.getContactOrglookUpbtn().click();
//		
//		
//		// switch to child window
//		wLib.switchToTabOnURL(driver, "module=Accounts");
//		
//		
//		cp.getContactsavebutton().click();
//		
//		
//		
//		}
//}
//				
////		// step 4:enter all the details and create new organisation
////		driver.findElement(By.name("accountname")).sendKeys(orgName);
////		driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
////
////		// verify header phone number info Expected Result
////		String headerInfo = driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText();
////		if (headerInfo.contains(orgName)) {
////			System.out.println(orgName + "is created==PASS");
////		} else {
////			System.out.println(orgName + "is not created==FAIL");
////		}
////
////		// step 5:navigate to contact module
////		driver.findElement(By.linkText("Contacts")).click();
////
////		// step 6:click on "create contact" button
////		driver.findElement(By.xpath("//img[@title='Create Contact...']")).click();
////
////		// step 7:enter all the details and create new organisation
////		driver.findElement(By.name("lastname")).sendKeys(ContactLastName);
////		driver.findElement(By.xpath("//input[@name='account_name']/following-sibling::img")).click();
////
////		// switch to child window
////		wLib.switchToTabOnURL(driver, "module=Accounts");
////		
//////		Set<String> set = driver.getWindowHandles();
//////		Iterator<String> it = set.iterator();
//////
//////		while (it.hasNext()) {
//////			String windowID = it.next();
//////			driver.switchTo().window(windowID);
//////
//////			// how to capture title of the page
//////			String actUrl = driver.getCurrentUrl();
//////			if (actUrl.contains("module=Accounts")) {
//////				break;
//////			}
//////		}
////
////		driver.findElement(By.name("search_text")).sendKeys(orgName);
////		driver.findElement(By.name("search")).click();
////		// driver.findElement(By.xpath("//a[text()='FaceBook_304']"));
////		driver.findElement(By.xpath("//a[text()='" + orgName + "']")).click();// here orgName is dynamic
////
////		// switch to parent window
////		wLib.switchToTabOnURL(driver, "Contacts&action");
//		
////		Set<String> set1 = driver.getWindowHandles();
////		Iterator<String> it1 = set1.iterator();
////
////		while (it1.hasNext()) {
////			String windowID = it1.next();
////			driver.switchTo().window(windowID);
////
////			// how to capture title of the page
////			String actUrl = driver.getCurrentUrl();
////			if (actUrl.contains("Contacts&action")) {
////				break;
////			}
////		}
//
////		driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
////
////		// verify header phone number info expected result
////		headerInfo = driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText();
////		if (headerInfo.contains(ContactLastName)) {
////			System.out.println(ContactLastName + "is created==PASS");
////		} else {
////			System.out.println(ContactLastName + "is not created==FAIL");
////		}
////
////		// verify header orgName info Expected Result
////		String actOrgName = driver.findElement(By.id("mouseArea_Organization Name")).getText();
////		System.out.println(actOrgName);
////		if (actOrgName.trim().equals(orgName)) {
////			System.out.println(orgName + "is created==PASS");
////		} else {
////			System.out.println(orgName + "is not created==FAIL");
////		}
