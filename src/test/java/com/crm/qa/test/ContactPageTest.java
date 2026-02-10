package com.crm.qa.test;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;

import com.crm.qa.base.TestBase;
import com.crm.qa.pages.ContactsPage;
import com.crm.qa.pages.HomePage;
import com.crm.qa.pages.LoginPage;
import com.crm.qa.pages.ProfilePage;
import com.crm.qa.util.TestUtil;

public class ContactPageTest extends TestBase{
	
	ContactsPage contactsPage ;
	HomePage homePage ;
	ProfilePage profile ;
	LoginPage loginPage ;

	String sheetName = "Sheet 1";
	
	public ContactPageTest() {
		
		super();
	}
	
	@BeforeMethod
	public void SetUp() {
		
		initialization();
		homePage = new HomePage();

		loginPage=homePage.goToLoginPage();
		profile= loginPage.login(properties.getProperty("email"), properties.getProperty("password"));
	}
	
	@DataProvider
	public Object[][] getTestData() {
		Object data[][] = TestUtil.getTestData(sheetName);
		return data;
		
	}
	
	@Test(dataProvider="getTestData")
	public void verifyCreateNewContact(String fName,String lName) throws InterruptedException {
		
		
		contactsPage=profile.goToContactsPage();
		//contactsPage.createNewContact("fName", "lName");
		contactsPage.createNewContact(fName, lName);	
		
	}
	
	@Test
	public void verifyprintContactNames() {
		contactsPage=profile.viewContactsList();
		contactsPage.printContactNames();
		
	}
	
	@AfterMethod
	public void tearDown() {
		
		driver.quit();
	}
	
	

}
