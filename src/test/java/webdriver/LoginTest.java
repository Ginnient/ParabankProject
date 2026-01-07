package webdriver;

import org.testng.annotations.Test;

import pages.LoginPage;

public class LoginTest extends BaseClass{
	
	@Test
	public void LoginSuccessTest() throws InterruptedException {
		LoginPage lp = new LoginPage();
		lp.loginFunction("JohnD","P@ssw0rd");
		
		String expMsg = "Welcome";
		lp.MessageValidation(expMsg);
		
	}
	@Test
	public void LoginFailureTest() throws InterruptedException {
		LoginPage lp = new LoginPage();
		lp.loginFunction("standard_user","wrongpassword");
		
		String expMsg2 = "Error!";
		lp.MessageValidation2(expMsg2);
		
		
	}
}
