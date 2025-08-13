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
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.comcast.crm.generic.fileutility.ExcelUtility;
import com.comcast.crm.generic.fileutility.FileUtility;
import com.comcast.crm.generic.webdriverutility.JavaUtility;
import com.comcast.crm.objectrepositaryutility.CreatingNewOrganizationPage;
import com.comcast.crm.objectrepositaryutility.HomePage;
import com.comcast.crm.objectrepositaryutility.LoginPage;
import com.comcast.crm.objectrepositaryutility.OrganizationInfoPage;
import com.comcast.crm.objectrepositaryutility.OrganizationsPage;

public class CreateOrganisationTestPOMDesignTechnique {
	public static void main(String[] args) throws EncryptedDocumentException, IOException, InterruptedException {
		//create object
       FileUtility fLib=new FileUtility();
       ExcelUtility eLib=new ExcelUtility();
       JavaUtility jLib=new JavaUtility();
		
		String BROWSER = fLib.getDataFromPropertiesFile("browser");
		String URL = fLib.getDataFromPropertiesFile("url");
		String USERNAME =fLib.getDataFromPropertiesFile("username");
		String PASSWORD = fLib.getDataFromPropertiesFile("password");

		// read test script data from excel file
		
		String orgName = eLib.getDataFromExcel("org", 1, 2)+ jLib.getRandomNumber();
		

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
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get(URL);
        LoginPage lp=new LoginPage(driver);
//		LoginPage lp = PageFactory.initElements(driver, LoginPage.class);
//		lp.getUsernameEdit().sendKeys("admin");
//		lp.getPasswordEdit().sendKeys("admin");
//		lp.getLoginBtn().click();
//		lp.loginToApp(USERNAME, PASSWORD);
		lp.loginToApp("admin", "admin");
		
		// step 2:navigate to organisation module
		HomePage hp=new HomePage(driver);
		hp.getOrgLink().click();
//		hp.navigateToCampaignPage();

		// step 3:click on "create Organisation" button
		OrganizationsPage cnp=new OrganizationsPage(driver);
//		Thread.sleep(3000);
		cnp.getCreateNewOrgBtn().click();

		// step 4:enter all the details and create new organisation
		CreatingNewOrganizationPage cnop=new CreatingNewOrganizationPage(driver);
		cnop.createOrg(orgName);
		
		// verify header message expected result
		 OrganizationInfoPage oip=new OrganizationInfoPage(driver);
		 String actOrgName=oip.getHeaderMsg().getText();
		 if(actOrgName.contains(orgName)) {
			 System.out.println(orgName + "name is verified==PASS");
		 }else {
			 System.out.println(orgName + "name is not verified==FAIL");
		 }
		
			// step 5:logout
		 hp.logout();
		 
		driver.quit();
	}
}
