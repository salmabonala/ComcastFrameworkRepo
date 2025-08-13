package com.comcast.crm.objectrepositaryutility;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.comcast.crm.generic.webdriverutility.WebDriverUtility;

public class LoginPageForBaseClass extends WebDriverUtility {
    
	WebDriver driver;
	public LoginPageForBaseClass(WebDriver driver) {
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
	public void loginToapp(String url, String username, String password) {
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		waitForPageToLoad(driver);
		driver.get(url);
		driver.manage().window().maximize();
		 usernameEdit.sendKeys(username);
		 passwordEdit.sendKeys(password);
		 loginBtn.click();//this is called b/s library
	}
}
