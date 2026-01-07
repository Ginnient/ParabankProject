package pages;



import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import webdriver.BaseClass;

public class LoginPage {
	
WebDriver driver = BaseClass.driver;
	
	
	public void loginFunction (String usernameVal, String passwordVal) throws InterruptedException {
		

		//2 enter username
	
		WebElement username = driver.findElement(By.name("username"));
		username.sendKeys(usernameVal);
		
		//3 enter password
		
		WebElement password = driver.findElement(By.name("password"));
		password.sendKeys(passwordVal);
		
		//4 click login
		WebElement login = driver.findElement(By.xpath("//input [@value='Log In']"));
		login.click();
		
	}
	
	public void MessageValidation(String expMsg) {
		
		//5 Assertion
		WebElement message = driver.findElement(By.xpath("//p [@class='smallText']/b"));
		String actMsg = message.getText();
		Assert.assertEquals(actMsg, expMsg);
		
	}
	
	public void MessageValidation2(String expMsg2) {
			
			//5 Assertion error
			WebElement message = driver.findElement(By.xpath("//h1 [@class='title']"));
			String actMsg2 = message.getText();
			Assert.assertEquals(actMsg2, expMsg2);
		}

}
