package com.crm.qa.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.crm.qa.base.TestBase;

public class LoginPage extends TestBase{
	
	//public static WebDriver driver;
	
	//PageFactory or Object Repository
	@FindBy(name="email")
	WebElement email;
	
	@FindBy(name="password")
	WebElement password;
	
	@FindBy(xpath="//div[@class='ui fluid large blue submit button']")
	WebElement submitBtn;
	
	public LoginPage() {
		PageFactory.initElements(driver, this);
		
	}
	
	//Actions
	public ProfilePage login(String usr, String pwd) {
		
		
		email.sendKeys(usr);
		password.sendKeys(pwd);
		submitBtn.click();
		
		return new ProfilePage();
	}
	
	

}
