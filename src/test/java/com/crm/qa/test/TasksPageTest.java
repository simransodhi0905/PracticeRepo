package com.crm.qa.test;

import java.util.List;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.crm.qa.base.TestBase;
import com.crm.qa.pages.HomePage;
import com.crm.qa.pages.LoginPage;
import com.crm.qa.pages.ProfilePage;
import com.crm.qa.pages.TasksPage;
import com.crm.qa.util.TestUtil;

public class TasksPageTest extends TestBase{
	
	ProfilePage profile;
	LoginPage loginPage;
	HomePage homePage;
	TasksPage tasksPage;
	
	public TasksPageTest() {
		
		super();
	}
	
	@BeforeMethod
	
	public void SetUp() {
		
		initialization();
		homePage= new HomePage();
		profile = new ProfilePage();
		tasksPage= new TasksPage();
		loginPage = homePage.goToLoginPage();
		profile= loginPage.login(properties.getProperty("email"), properties.getProperty("password"));
		
	}
	
	@Test
	public void verifyActionDropdownOption(){
		
		tasksPage = profile.viewTasksList();
		tasksPage.getActionDropdown();
	}
	
	@Test
	public void verifyIsDropdownSorted() {
		
		profile.viewTasksList();

		List<String> original = tasksPage.getActionDropdown();
		List<String> sorted = TestUtil.sortTexts(original);
		Assert.assertEquals(original, sorted,"Dropdown not sorted");
		
	}
	
	@AfterMethod
	public void tearDown() {
		
		driver.quit();
	}

}
