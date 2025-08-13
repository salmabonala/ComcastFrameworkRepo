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
//import com.comcast.crm.generic.webdriverutility.WebDriverUtility;
//import com.comcast.crm.objectrepositaryutility.ContactPage;
//import com.comcast.crm.objectrepositaryutility.CreateContactWithSupportDate;
//import com.comcast.crm.objectrepositaryutility.CreatingNewContactPage;
//import com.comcast.crm.objectrepositaryutility.CreatingNewOrganizationPage;
//import com.comcast.crm.objectrepositaryutility.HomePage;
//import com.comcast.crm.objectrepositaryutility.NewContactInfoPage;
//import com.comcast.crm.objectrepositaryutility.NewContactPage;
//import com.comcast.crm.objectrepositaryutility.NewCreateContactPage;
//import com.comcast.crm.objectrepositaryutility.NewCreateOrganizationPage;
//import com.comcast.crm.objectrepositaryutility.NewHomePage;
//import com.comcast.crm.objectrepositaryutility.NewOrganizationPage;
//import com.comcast.crm.objectrepositaryutility.OrganizationsPage;
//
//public class CreateContactMergingAllContactModuleUsingBatchExecution extends BaseClass {
//	@Test
//	public void CreateContactTestUsingBaseClass() throws EncryptedDocumentException, IOException, InterruptedException {
//
//		// read test script data from excel file
//		String LastName = eLib.getDataFromExcel("contact", 1, 2) + jLib.getRandomNumber();
//
//		// step 2:navigate to contact module
//		NewHomePage hp=new NewHomePage(driver);
//		hp.getContact().click();
//		
//		// step 3:click on "create contact" button
//		NewContactPage cp=new NewContactPage(driver);
//		cp.getCreateContact().click();
//		
//		// step 4:enter all the details and create new contact
//		NewCreateContactPage ccp=new NewCreateContactPage(driver);
//		ccp.getContactName().sendKeys(LastName);
//		ccp.getSavecontact().click();
//		
//		NewContactInfoPage cip=new NewContactInfoPage(driver);
//		String actlastName=cip.getContactInfo().getText();
//		
//		
//		// verify header phone number info Expected Result
//		String actLastName = driver.findElement(By.id("dtlview_Last Name")).getText();
//		if (actLastName.contains(LastName)) {
//			System.out.println(LastName + " information is verified==PASS");
//		} else {
//			System.out.println(LastName + "information is not verified==FAIL");
//		}
//	
//	}
//
//	
//	@Test
//	public void CreateContactWithSupportDateTest() throws EncryptedDocumentException, IOException, InterruptedException {
//
//		// read test script data from excel file
//		String LastName = eLib.getDataFromExcel("contact", 4, 2) + jLib.getRandomNumber();
//		
//		// step 4:enter all the details and create new organisation
//		String startDate=jLib.getSystemDateYYYYDDMM();
//		String endDate=jLib.getRequiredDateYYYYDDMM(30);
//		
//		NewHomePage hp=new NewHomePage(driver);
//		hp.getContact().click();
//	
//		NewContactPage cp=new NewContactPage(driver);
//		cp.getCreateContact().click();
//		
//		NewCreateContactPage ccp=new NewCreateContactPage(driver);
//		ccp.getContactName().sendKeys(LastName);
//		ccp.getStartDate().clear();
//		ccp.getStartDate().sendKeys(startDate);
//		ccp.getEndDate().clear();
//		ccp.getEndDate().sendKeys(endDate);
//		ccp.getSavecontact().click();
//		
//		NewContactInfoPage cip=new NewContactInfoPage(driver);
//		cip.getContactInfo().getText();
//		String actStartDate = cip.getStartDateInfo().getText();
//		String actEndDate = cip.getEndDateInFo().getText();
//		
//		if (actStartDate.equals(startDate)) {
//			System.out.println(startDate + " information is verified==PASS");
//		} else {
//			System.out.println(startDate + "information is not verified==FAIL");
//		}
//
//		if (actEndDate.equals(endDate)) {
//			System.out.println(endDate + " information is verified==PASS");
//		} else {
//			System.out.println(endDate + "information is not verified==FAIL");
//			hp.logout();
//		}
//			
//	}
//
//	@Test
//	public void CreateContactWithOrgTest() throws Throwable {
//		
//		WebDriverUtility wLib=new WebDriverUtility();
//		// read test script data from excel file
//		String orgName = eLib.getDataFromExcel("contact", 7, 2)+jLib.getRandomNumber() ;
//		String ContactLastName = eLib.getDataFromExcel("contact", 7, 3);
//		
//		// step 2:navigate to organisation module
//		NewHomePage hp = new NewHomePage(driver);
//		hp.getOrg().click();
//
//		// step 3:click on "create Organisation" button
//		NewOrganizationPage op = new NewOrganizationPage(driver);
//		op.getCreateOrganization().click();
//	
//		NewCreateOrganizationPage cop=new NewCreateOrganizationPage(driver);
//		cop.getAccountName().sendKeys(orgName);
//		cop.getSaveOrganization().click();
//		Thread.sleep(2000);
//		hp.getContact().click();
//			
//		NewContactPage cp=new NewContactPage(driver);
//		cp.getCreateContact().click();
//		
//		NewCreateContactPage ccp=new NewCreateContactPage(driver);
//		String parent=driver.getWindowHandle();
//			
//		ccp.getContactName().sendKeys(ContactLastName);
//		ccp.getOrglink().click();
//		Thread.sleep(2000);
//		
//		
//		//switch to child window
//		wLib.switchToTabOnURL(driver, "module=Accounts");
//
//		ccp.getOrgname().sendKeys(orgName);
//		ccp.getSearchorg().click();
//		Thread.sleep(2000);
//	    driver.findElement(By.xpath("//a[text()='" + orgName + "']")).click();
//
//	    Thread.sleep(2000);
//		driver.switchTo().window(parent);
//		
//		ccp.getSavecontact().click();
//		
//		//
//		NewContactInfoPage cip=new NewContactInfoPage(driver);
//		String ContactName=	cip.getContactInfo().getText();
//		String	orgname=cip.getOrgname().getText().trim();
//		
//		String headerInfo = driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText();
//		if (headerInfo.contains(orgName)) {
//			System.out.println(orgName + "is created==PASS");
//		} else {
//			System.out.println(orgName + "is not created==FAIL");
//		}
//		//
//		if (headerInfo.contains(ContactLastName)) {
//			System.out.println(ContactLastName + "is created==PASS");
//		} else {
//			System.out.println(ContactLastName + "is not created==FAIL");
//		}
//	}
//}
