package com.crm.qa.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.crm.qa.base.TestBase;
import com.crm.qa.util.TestUtil;

public class HomePage extends TestBase{
	
	LoginPage loginPage = new LoginPage();
	
	@FindBy(xpath="//img[@alt='free crm logo']")
	WebElement logo;
	
	@FindBy(xpath="//span[text()='Log In']")
	WebElement loginButton;
	

	
	public HomePage() {
		
		PageFactory.initElements(driver, this);
		
	}
	
	public String validateHomePageTitle() {
		
		return driver.getTitle();
		
	}
	
	public boolean validateCRMImage() {
		return logo.isDisplayed();
	}
	
	public  LoginPage goToLoginPage() {
		
		//loginButton.click();
		TestUtil.clickOn(3, loginButton);
		
		return new LoginPage();	
	}
	

	

}
