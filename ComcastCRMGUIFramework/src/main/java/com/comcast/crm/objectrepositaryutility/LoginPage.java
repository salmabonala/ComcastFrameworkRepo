package com.comcast.crm.objectrepositaryutility;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.comcast.crm.generic.webdriverutility.WebDriverUtility;

public class LoginPage {
    //rule 1: create a separate java class
	//rule 2: object creation
	//constructor will simplify test script development this is called object initialization
	WebDriver driver;
	public LoginPage(WebDriver driver) {
		this.driver=driver;
		 PageFactory.initElements(driver, this);
	}
	
	@FindBy(name="user_name")
	private WebElement usernameEdit;
	
	@FindBy(name="user_password")
	private WebElement passwordEdit;
	
	@FindBy(id="submitButton")
	private WebElement loginBtn;
	
	//Rule 3:object initialization[initialization should be done in test script not in pom classes]
	//Rule 4:object encapsulation

	public WebElement getUsernameEdit() {
		return usernameEdit;
	}

	public WebElement getPasswordEdit() {
		return passwordEdit;
	}

	public WebElement getLoginBtn() {
		return loginBtn;
	}
	
	//rule 5:provide action
	public void loginToApp(String username, String password) {
		driver.manage().window().maximize();
		 usernameEdit.sendKeys(username);
		 passwordEdit.sendKeys(password);
		 loginBtn.click();//this is called b/s library
	}
}
//in one method we are calling another utility method
//in webdriver utility there is a method called wait for page to load
//create object and call
//extend class and call