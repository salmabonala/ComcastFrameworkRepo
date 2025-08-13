package com.comcast.crm.objectrepositaryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.comcast.crm.generic.webdriverutility.WebDriverUtility;
/**
 * 
 * @author Salma 
 * 
 *contains login page elements and business library like login() 
 * 
 */
public class NewLoginPage extends WebDriverUtility {
	WebDriver driver;
	public NewLoginPage(WebDriver driver) {
		this.driver=driver;
		 PageFactory.initElements(driver, this);
	}
	@FindBy(name="user_name")
	private WebElement usernameEdit;
	
	@FindBy(name="user_password")
	private WebElement passwordEdit;
	
	@FindBy(id="submitButton")
	private WebElement loginbtn;
	public WebDriver getDriver() {
		return driver;
	}

	public WebElement getUser() {
		return usernameEdit;
	}

	public WebElement getPassword() {
		return passwordEdit;
	}

	public WebElement getLoginbtn() {
		return loginbtn;
	}
	
/**
 * login to application based username, password, arguments
 * @param username
 * @param password
 */
	public void login(String username, String password) {
	usernameEdit.sendKeys(username);
	passwordEdit.sendKeys(password);
	loginbtn.click();
	}	
}
