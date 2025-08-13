package practice.test;
//Erase
import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.comcast.crm.generic.fileutility.ExcelUtility;

public class GetProductInfoTest3 {
@Test(dataProvider="getData")
public void getProductInfoTest(String brandName, String productName) {
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	driver.get("https://www.amazon.in/");
	
	//search product
    driver.findElement(By.id("twotabsearchtextbox")).sendKeys(brandName,Keys.ENTER);

    //capture product info
	String x="(//span[contains(text(),'"+productName+"')]/../../../../div[3]/descendant::a/span/span)[2]";
	String price = driver.findElement(By.xpath(x)).getText();
	System.out.println(price);
	 WebElement popup = driver.findElement(By.xpath("//button[text()='Continue shopping']"));
	if(popup.isDisplayed()) {
		popup.click();
	}
}
@DataProvider
public Object[][] getData() throws EncryptedDocumentException, IOException {
	ExcelUtility eLib=new ExcelUtility();
	int rowCount=eLib.getRowCount("product");
	
	Object[][] objArr=new Object[rowCount][2];
	
	for(int i=0; i<=rowCount; i++) {
	objArr[i][0]=eLib.getDataFromExcel("product", i+1, 0);
	objArr[i][1]=eLib.getDataFromExcel("product", i+1, 1);
	
//	objArr[1][0]="iphone";
//	objArr[1][1]="Apple iPhone 15 (128 GB) - Black";
//	
//	objArr[2][0]="iphone";
//	objArr[2][1]="Apple iPhone 15 (128 GB) - Pink";
	}
	return objArr;
}
}
