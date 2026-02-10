package com.crm.qa.test;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.crm.qa.base.TestBase;
import com.crm.qa.pages.HomePage;
import com.crm.qa.pages.LoginPage;

public class HomePageTest extends TestBase{
	
	HomePage homePage;
	LoginPage loginPage;
	
	public HomePageTest() {
		
		super();
	}
	
	@BeforeMethod
	
	public void SetUp() {
		
		initialization();
		homePage = new HomePage();
		
		
	}
	
	@Test(priority=1)
	public void homePageTitleTest() {
		
		String title = homePage.validateHomePageTitle();
		Assert.assertEquals(title, "#1 Free CRM Business Software - Free Forever");
	}
	
	@Test(priority=2)
	public void logoTest() {
		
		Boolean flag = homePage.validateCRMImage();
		Assert.assertTrue(flag);
	}
	
	@Test(priority=3)
	public LoginPage goToLoginPageTest() {
		
		loginPage = homePage.goToLoginPage();
		return loginPage;
		
	}
	
	@AfterMethod
	public void tearDown() {
		
		driver.quit();
	}
	
	

}
