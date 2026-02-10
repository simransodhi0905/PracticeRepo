package com.crm.qa.test;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.crm.qa.base.TestBase;
import com.crm.qa.pages.HomePage;
import com.crm.qa.pages.LoginPage;
import com.crm.qa.pages.ProfilePage;

public class LoginPageTest extends TestBase {
	
	ProfilePage profile;
	HomePage homePage;
	LoginPage loginPage;

	
	
	LoginPageTest(){
		super();
	
}
	
	@BeforeMethod
	
	public void SetUp() {
		
		initialization();
		homePage = new HomePage();
		loginPage=homePage.goToLoginPage();

		
		
	}
	
	@Test
	 public void loginTest() {
		profile=loginPage.login(properties.getProperty("email"), properties.getProperty("password"));
		
		
		
	}
	
}
