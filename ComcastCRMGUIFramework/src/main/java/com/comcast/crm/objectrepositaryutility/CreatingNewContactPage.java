package com.comcast.crm.objectrepositaryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CreatingNewContactPage {
	WebDriver driver;

	public CreatingNewContactPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//img[@alt='Create Contact...']")
	private WebElement creatingnewcontact;

	@FindBy(xpath = "//input[@name='lastname']")
	private WebElement createcontactlastname;
	
	
	public WebDriver getDriver() {
		return driver;
	}

	public WebElement getCreatingnewcontact() {
		return creatingnewcontact;
	}

	public WebElement getCreatecontactlastname() {
		return createcontactlastname;
	}
	
	
}
