package com.comcast.crm.objectrepositaryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class NewCreateOrganizationPage {
	WebDriver driver;

	public NewCreateOrganizationPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(name="accountname")
	private WebElement orgName;
	
	@FindBy(xpath="//input[@title='Save [Alt+S]']")
	private WebElement saveOrganization;
	
	@FindBy(name="industry")
	private WebElement industrydropdown;
	
	@FindBy(name="accounttype")
	private WebElement typedropdown;
	
	@FindBy(id="phone")
	private WebElement phoneNo;

	public WebDriver getDriver() {
		return driver;
	}

	public WebElement getOrgName() {
		return orgName;
	}

	public WebElement getSaveOrganization() {
		return saveOrganization;
	}

	public WebElement getIndustrydropdown() {
		return industrydropdown;
	}

	public WebElement getTypedropdown() {
		return typedropdown;
	}

	public WebElement getPhoneNo() {
		return phoneNo;
	}
	
}
