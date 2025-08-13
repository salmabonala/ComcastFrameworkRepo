package com.comcast.crm.objectrepositaryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class NewOrganizationPage {
	WebDriver driver;
	public NewOrganizationPage(WebDriver driver) {
		this.driver=driver;
		 PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//img[@title='Create Organization...']")
	private WebElement createOrganization;
	
	@FindBy(name="search_text")
	private WebElement searchOrg;
	
	@FindBy(name="search_field")
	private WebElement selectOrg;
	
	public WebDriver getDriver() {
		return driver;
	}

	public WebElement getCreateOrganization() {
		return createOrganization;
	}

	public WebElement getSearchOrg() {
		return searchOrg;
	}

	public WebElement getSelectOrg() {
		return selectOrg;
	}

	public WebElement getSearchbtn() {
		return searchbtn;
	}

	@FindBy(name="submit")
	private WebElement searchbtn;
	
}
