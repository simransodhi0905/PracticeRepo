package com.crm.qa.test;

import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.crm.qa.base.TestBase;
import com.crm.qa.pages.HomePage;
import com.crm.qa.pages.LoginPage;
import com.crm.qa.pages.ProfilePage;
import com.crm.qa.util.TestUtil;

public class profilePageTest extends TestBase {
	
	ProfilePage profile;
	LoginPage loginPage;
	HomePage homePage;
	public profilePageTest() {
		
		super();
	}
	
	@BeforeMethod
	
	public void SetUp() {
		
		initialization();
		profile = new ProfilePage();
		homePage= new HomePage();
		loginPage = homePage.goToLoginPage();
		profile= loginPage.login(properties.getProperty("email"), properties.getProperty("password"));
		
	}
	
	@Test
	
	public void userNameDisplayedtest() {
		
		String user = profile.validateUsername();
		Assert.assertEquals(user, properties.getProperty("username"));
		
	}
	
	@Test
	
	public void menuItemsDisplayedtest() {
		
		List<WebElement> originalList=profile.getMenuItems();
		List<String> actualList=TestUtil.convertToText(originalList);
		List<String> expectedList=Arrays.asList("Home", "Calendar", "Contacts","Companies", "Deals","Tasks","Cases","Calls","Documents","Email","Campaigns","Forms","Reports");
		Assert.assertEquals(actualList,expectedList);
	}
	
	@AfterMethod
	public void tearDown() {
		
		driver.quit();
	}
	
	

	

}
