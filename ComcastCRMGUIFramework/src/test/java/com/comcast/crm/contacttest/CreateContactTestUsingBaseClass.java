package com.comcast.crm.contacttest;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.testng.annotations.Test;

import com.comcast.crm.basetest.BaseClass;
import com.comcast.crm.objectrepositaryutility.ContactPage;
import com.comcast.crm.objectrepositaryutility.CreatingNewContactPage;
import com.comcast.crm.objectrepositaryutility.HomePage;

public class CreateContactTestUsingBaseClass extends BaseClass {
	@Test
	public void createContactTestUsingBaseClass() throws EncryptedDocumentException, IOException {

		// read test script data from excel file
		String LastName = eLib.getDataFromExcel("contact", 1, 2) + jLib.getRandomNumber();

		// step 2:navigate to contact module
		HomePage hp = new HomePage(driver);
		hp.getContactLink().click();

		// step 3:click on "create contact" button

		// step 4:enter all the details and create new contact
		CreatingNewContactPage cpp = new CreatingNewContactPage(driver);

		cpp.getCreatingnewcontact().click();

		// step 05:
		ContactPage cp = new ContactPage(driver);
		cp.getLastnamecontact().sendKeys(LastName);
		cp.getContactsavebutton().click();

		// verify header phone number info Expected Result
		String actLastName = driver.findElement(By.id("dtlview_Last Name")).getText();
		if (actLastName.equals(LastName)) {
			System.out.println(LastName + " information is verified==PASS");
		} else {
			System.out.println(LastName + "information is not verified==FAIL");
		}

	}
}
