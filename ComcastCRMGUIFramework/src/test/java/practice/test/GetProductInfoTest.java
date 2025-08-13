package practice.test;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class GetProductInfoTest {
@Test
public void getProductInfoTest() {
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	driver.get("https://www.amazon.in/");
	//driver.findElement(By.xpath("//button[text()='Continue shopping']")).click();
	
	//search product
    driver.findElement(By.id("twotabsearchtextbox")).sendKeys("iphone",Keys.ENTER);

    //capture product info
	//String x = "(//span[text()='Apple iPhone 15 (128 GB) - Blue']/../../../../div[3]/descendant::a/span/span)[1]";
    String x="(//span[contains(text(),'iPhone 16 128 GB: 5G Mobile Phone with Camera Control, A18 C')]/../../../../div[3]/descendant::a/span/span)[2]";
	String price = driver.findElement(By.xpath(x)).getText();
	System.out.println(price);
}
}
