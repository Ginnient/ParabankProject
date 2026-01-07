package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import webdriver.BaseClass;

public class RegisterPage {

WebDriver driver = BaseClass.driver;
	
	
	public void registerFunction () throws InterruptedException {
		
		WebElement registerBtn = driver.findElement(By.xpath("//a [contains(text(),'Register')]"));
		registerBtn.click();
		
		WebElement firstName = driver.findElement(By.id("customer.firstName"));
		firstName.sendKeys("John");
		
		WebElement lastName = driver.findElement(By.id("customer.lastName"));
		lastName.sendKeys("Doe");
		
		WebElement address = driver.findElement(By.id("customer.address.street"));
		address.sendKeys("Nothing St.");
		
		WebElement city = driver.findElement(By.id("customer.address.city"));
		city.sendKeys("Boulder City");
		
		WebElement state = driver.findElement(By.id("customer.address.state"));
		state.sendKeys("Ohio");
		
		WebElement zipCode = driver.findElement(By.id("customer.address.zipCode"));
		zipCode.sendKeys("1200");
		
		WebElement phoneNumber = driver.findElement(By.id("customer.phoneNumber"));
		phoneNumber.sendKeys("09123498723");
		
		WebElement ssn = driver.findElement(By.id("customer.ssn"));
		ssn.sendKeys("123123123");
		
		WebElement username = driver.findElement(By.id("customer.username"));
		username.sendKeys("JohnD");
		
		WebElement password = driver.findElement(By.id("customer.password"));
		password.sendKeys("P@ssw0rd");
		
		WebElement confirmPass = driver.findElement(By.id("repeatedPassword"));
		confirmPass.sendKeys("P@ssw0rd");
	
		WebElement register = driver.findElement(By.xpath("//input [@value='Register']"));
		register.click();
		
	}
	
	public void MessageValidation(String expMsg) {
		
		//5 Assertion
		WebElement message = driver.findElement(By.xpath("//p [contains(text(),'Your account was created successfully. You are now logged in.')]"));
		String actMsg = message.getText();
		Assert.assertEquals(actMsg, expMsg);
		
	}
}
