package com.comcast.crm.objectrepositaryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class NewOrganizationInfoPage {
	WebDriver driver;
	public NewOrganizationInfoPage(WebDriver driver) {
		this.driver=driver;
		 PageFactory.initElements(driver, this);
	}
	@FindBy(xpath="//span[@class='dvHeaderText']")
	private WebElement organizationInfo;
	
	@FindBy(id="dtlview_Phone")
	private WebElement verifyphoneInfo;
	
    @FindBy(id="dtlview_Industry")
    private WebElement verifiedindustrytext;

    @FindBy(id="dtlview_Type")
    private WebElement verifiedtypetext;
    
    

    public WebElement getVerifiedtypetext() {
		return verifiedtypetext;
	}


    public WebElement getVerifiedindustrytext() {
		return verifiedindustrytext;
	}


    public WebDriver getDriver() {
	return driver;
   }

	public WebElement getOrganizationInfo() {
		return organizationInfo;
	}

	public WebElement getPhoneInfo() {
		return verifyphoneInfo;
	}
	
}
