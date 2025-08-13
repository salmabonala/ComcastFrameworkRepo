package com.comcast.crm.objectrepositaryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ContactPage {
	WebDriver driver;
	public ContactPage(WebDriver driver) {
		this.driver=driver;
		 PageFactory.initElements(driver, this);
	}
	@FindBy(linkText="Contacts")
	private WebElement contactlink;
	
	@FindBy(xpath="//img[@title='Create Contact...']")
	private WebElement createNewContactButton;
	
	@FindBy(name="search_text")
	private WebElement searchfor;
	
	@FindBy(name="lastname")
	private WebElement lastnamecontact;
	
	@FindBy(name="account_name")
	private WebElement orgnamecontact;
	
	@FindBy(xpath="//img[@title='Select']/../..//td[text()='Organization Name 			']")
	private WebElement orgNameLookUp;
	
	@FindBy(name="button")
	private WebElement contactsavebutton;
	
	@FindBy(xpath="//input[@name='account_name']/following-sibling::img")
	private WebElement contactOrglookUpbtn;
	
	public WebElement getContactlink() {
		return contactlink;
	}

	public WebElement getContactOrglookUpbtn() {
		return contactOrglookUpbtn;
	}

	public WebElement getSearchfor() {
		return searchfor;
	}

	public WebElement getLastnamecontact() {
		return lastnamecontact;
	}

	public WebElement getCreateNewContactButton() {
		return createNewContactButton;
	}


	public WebElement getOrgnamecontact() {
		return orgnamecontact;
	}

	public WebElement getOrgNameLookUp() {
		return orgNameLookUp;
	}

	public WebElement getContactsavebutton() {
		return contactsavebutton;
	}
}
	
