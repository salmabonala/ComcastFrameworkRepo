package practice.test;
/**
 * test class for Contact module
 * @author Salma
 */

import org.testng.annotations.Test;

import com.comcast.crm.basetest.BaseClass;
import com.comcast.crm.objectrepositaryutility.LoginPage;
import com.comcast.crm.objectrepositaryutility.NewLoginPage;

public class SearchContactTest extends BaseClass{
	/**
	 * Scenario : login()==> navigatecontact==>createContact()==verify
	 */
	
@Test
public void searchContactTest() {
 NewLoginPage nlp=new NewLoginPage(driver);
 nlp.login("username", "password");
}
}
