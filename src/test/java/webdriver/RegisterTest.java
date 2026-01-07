package webdriver;

import org.testng.annotations.Test;

import pages.RegisterPage;

public class RegisterTest extends BaseClass{
	
	@Test
	public void SignUpSuccess() throws InterruptedException {
		RegisterPage rt = new RegisterPage();
		rt.registerFunction();
		
		String expMsg = "Your account was created successfully. You are now logged in.";
		rt.MessageValidation(expMsg);
	}
}
