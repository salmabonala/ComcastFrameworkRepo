package practice.test;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.annotations.Test;

import com.comcast.crm.basetest.BaseClass;

public class SampleTestForScreenshot {
@Test
public void amazonTest() throws IOException {
	
	WebDriver driver=new FirefoxDriver();
	driver.get("https://www.amazon.in/");
	
	//step 01:create an object to EventFiring WebDriver
	TakesScreenshot ts=(TakesScreenshot)BaseClass.sdriver;
	
	//step 02:use getScreenshotAs method to get the file type of screenshot
	File srcFile=ts.getScreenshotAs(OutputType.FILE);
	
	//step 03:store screenshot in local driver
	FileUtils.copyFile(srcFile, new File("./screenshotAmazonTest/test.png"));
	
}
}

//test.png this is the name of the file
//now i want to create this test file inside screenshot folder
//inorder to create inside screenshot folder i will use dot 
//dot means go to parent directory wherever file is available