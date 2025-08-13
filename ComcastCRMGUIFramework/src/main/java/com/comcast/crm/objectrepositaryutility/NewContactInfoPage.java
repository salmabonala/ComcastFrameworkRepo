package com.comcast.crm.objectrepositaryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class NewContactInfoPage {
	WebDriver driver;
	public NewContactInfoPage(WebDriver driver) {
		this.driver=driver;
		 PageFactory.initElements(driver, this);
	}
	
	
	@FindBy(id="dtlview_Last Name")
	private WebElement ContactInfo;
	
	@FindBy(id="dtlview_Support Start Date")
	private WebElement StartDateInfo;
	
	@FindBy(id="dtlview_Support End Date")
	private WebElement EndDateInFo;
	
	@FindBy(id="mouseArea_Organization Name")
	private WebElement orgname;
	public WebDriver getDriver() {
		return driver;
	}

	public WebElement getContactInfo() {
		return ContactInfo;
	}

	public WebElement getStartDateInfo() {
		return StartDateInfo;
	}

	public WebElement getEndDateInFo() {
		return EndDateInFo;
	}

	public WebElement getOrgname() {
		return orgname;
	}
	
}

