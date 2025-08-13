package com.comcast.crm.objectrepositaryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OrganizationsPage {
	WebDriver driver;
	public OrganizationsPage(WebDriver driver) {
		this.driver=driver;
		 PageFactory.initElements(driver, this);
	}
@FindBy(name="search_text")
private WebElement searchEdit;

@FindBy(name="search_field")
private WebElement searchDD;

@FindBy(name="submit")
private WebElement searchBtn;

@FindBy(xpath = "//input[@name='accountname']")
private WebElement organizationnametextfield;

@FindBy(xpath="//input[@title='Save [Alt+S]']")
private WebElement organizationsavebutton;


public WebElement getOrganizationsavebutton() {
	return organizationsavebutton;
}

public WebElement getOrganizationnametextfield() {
	return organizationnametextfield;
}

public WebElement getSearchBtn() {
	return searchBtn;
}

public WebElement getSearchEdit() {
	return searchEdit;
}

public WebElement getSearchDD() {
	return searchDD;
}
@FindBy(xpath="//img[@alt='Create Organization...']")
private WebElement createNewOrgBtn;

public WebElement getCreateNewOrgBtn() {
	return createNewOrgBtn;
}
}
