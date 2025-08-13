package com.comcast.crm.orgtest;

import java.io.FileInputStream;
import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import java.util.Random;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.comcast.crm.basetest.BaseClass;
import com.comcast.crm.generic.fileutility.ExcelUtility;
import com.comcast.crm.generic.fileutility.FileUtility;
import com.comcast.crm.generic.webdriverutility.JavaUtility;
import com.comcast.crm.generic.webdriverutility.UtilityClassObject;
import com.comcast.crm.listenerutility.ListenerImplementationClass;
import com.comcast.crm.objectrepositaryutility.NewCreateOrganizationPage;
import com.comcast.crm.objectrepositaryutility.NewHomePage;
import com.comcast.crm.objectrepositaryutility.NewOrganizationInfoPage;
import com.comcast.crm.objectrepositaryutility.NewOrganizationPage;

public class AssertionNewCreateOrganizationMerging extends BaseClass {
	@Test(groups="smokeTest")
	public void createorgtest() throws EncryptedDocumentException, IOException, InterruptedException {
		UtilityClassObject.getTest().log(Status.INFO, "read data from excel");
		//ListenerImplementationClass.test.log(Status.INFO, "read data from excel");
		// read test script data from excel file
		String orgName = eLib.getDataFromExcel("org", 1, 2) + jLib.getRandomNumber();
		System.out.println(orgName);

		// step 1:login to app
		NewHomePage hp = new NewHomePage(driver);

		// step 2:navigate to organization module
		UtilityClassObject.getTest().log(Status.INFO, "navigate to org page");
		hp.getOrg().click();

		
		UtilityClassObject.getTest().log(Status.INFO, "navigate to create org page");
		NewOrganizationPage op = new NewOrganizationPage(driver);
		op.getCreateOrganization().click();

		NewCreateOrganizationPage cop = new NewCreateOrganizationPage(driver);
		UtilityClassObject.getTest().log(Status.INFO, "create a new org");
		cop.getOrgName().sendKeys(orgName);
		
		UtilityClassObject.getTest().log(Status.INFO, orgName + "==> Create a new Org");
		cop.getSaveOrganization().click();

		Thread.sleep(3000);
		// verify header message expected result
		NewOrganizationInfoPage nop = new NewOrganizationInfoPage(driver);
		String headerInfo = nop.getOrganizationInfo().getText();
		// String headerInfo =
		// driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText();
		System.out.println(headerInfo);
		if (headerInfo.contains(orgName)) {
			System.out.println(orgName + " is created==PASS");
		} else {
			System.out.println(orgName + "is not created==FAIL");
		}

	}

	@Test(groups="regressionTest")
	public void createOrganizationWithIndustriesTest() throws EncryptedDocumentException, IOException {

		// read test script data from excel file
		String orgName = eLib.getDataFromExcel("org", 4, 2) + jLib.getRandomNumber();
		String industry = eLib.getDataFromExcel("org", 4, 3);
		String type = eLib.getDataFromExcel("org", 4, 4);

		// step 1:login to app
		NewHomePage hp = new NewHomePage(driver);

		// step 2:navigate to organization module
		hp.getOrg().click();

		// step 3:click on "create Organisation" button
		NewOrganizationPage op = new NewOrganizationPage(driver);
		op.getCreateOrganization().click();

		NewCreateOrganizationPage cop = new NewCreateOrganizationPage(driver);
		cop.getOrgName().sendKeys(orgName);
		cop.getIndustrydropdown().sendKeys(industry);
		cop.getTypedropdown().sendKeys(type);
		cop.getSaveOrganization().click();

		// verify header message expected result
		NewOrganizationInfoPage oip = new NewOrganizationInfoPage(driver);
		String actIndustries = oip.getVerifiedindustrytext().getText();
		if (actIndustries.equals(industry)) {
			System.out.println(industry + "information is verified==PASS");
		} else {
			System.out.println(industry + "information is not verified==FAIL");
		}

		NewOrganizationInfoPage noip = new NewOrganizationInfoPage(driver);
		String actType = noip.getVerifiedtypetext().getText();
		if (actType.equals(type)) {
			System.out.println(type + "information is verified==PASS");
		} else {
			System.out.println(type + "information is not verified==FAIL");
		}
	}

	@Test(groups="regressionTest")
	public void createOrgWithPhoneNumberTest() throws EncryptedDocumentException, IOException {

		// read test script data from excel file
		String orgName = eLib.getDataFromExcel("org", 7, 2) + jLib.getRandomNumber();
		String phoneNumber = eLib.getDataFromExcel("org", 7, 3);

		
		// step 1:login to app
				NewHomePage hp = new NewHomePage(driver);

		// step 2:navigate to organization module
				hp.getOrg().click();

		// step 3:click on "create Organisation" button
				NewOrganizationPage op=new NewOrganizationPage(driver);
				op.getCreateOrganization().click();
		
		// step 4:enter all the details and create new organisation
		NewCreateOrganizationPage cop=new NewCreateOrganizationPage(driver);
		cop.getOrgName().sendKeys(orgName);
		cop.getSaveOrganization().click();		

		// verify header phone number info Expected Result
		NewOrganizationInfoPage oip=new NewOrganizationInfoPage(driver);
		String actPhoneNumber=oip.getPhoneInfo().getText();
		if (actPhoneNumber.equals(phoneNumber)) {
			System.out.println(phoneNumber + " information is created==PASS");
		} else {
			System.out.println(phoneNumber + "information is not created==FAIL");
		}
		
	}
}
