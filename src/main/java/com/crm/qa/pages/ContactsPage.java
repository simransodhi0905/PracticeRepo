package com.crm.qa.pages;

import org.openqa.selenium.support.PageFactory;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.FindBys;
import org.openqa.selenium.support.PageFactory;

import com.crm.qa.base.TestBase;
import com.crm.qa.util.TestUtil;


public class ContactsPage extends TestBase{
	
	@FindBy(name="first_name")
	WebElement firstNameInput;
	
	@FindBy(xpath="//input[@name=\"last_name\"]")
	WebElement lastNameInput;
	
	@FindBy(xpath="//button[@class='ui linkedin button']/i")
	WebElement saveBtn;
	
	@FindBy(xpath="//tr/td[2]/a")
	List <WebElement> contactEntries;
	
	
	
	
	public ContactsPage() {
		
		PageFactory.initElements(driver, this);
		
	}
	
	public void createNewContact(String firstName, String lastName) throws InterruptedException  {
		
		Actions action=new Actions(driver);
		action.moveToElement(saveBtn).build().perform();

		//firstNameInput.click();
		lastNameInput.sendKeys(lastName);
		firstNameInput.sendKeys(firstName);	

		saveBtn.click();
		//TestUtil.clickOn(3, saveBtn);
		Thread.sleep(3000);
		System.out.println("Button clicked successfully");
		System.out.println("Demoing to push in Git");
<<<<<<< HEAD
		System.out.println("Demoing merge of develop with master");
=======
		System.out.println("Adding another line");

>>>>>>> 3f46bb94b8076cd54eb8bb079174a63890931e8b

	}
	
	
	public void printContactNames() {
		
		
		
		String before_path="//table[@class='ui celled definition sortable striped table custom-grid']/tbody/tr[";
		String after_path="]/td[2]";
		List<String> contactEntries2 = new ArrayList<>();
		
		System.out.println("Count of contacts"+contactEntries.size());
			for (WebElement con: contactEntries) {
				
				//System.out.println("Name of contact is"+con.getText());
				contactEntries2.add(con.getText());
			}	
			Collections.sort(contactEntries2);

		
	/*	for(int i=4; i>1;i--) {
			
			String name = driver.findElement(By.xpath(before_path+i+after_path)).getText();
			namesList.add(name);
			
			//System.out.println(name);
			/*if(name.contains("Tommy")) {
				
				driver.findElement(By.xpath("//table[@class='ui celled definition sortable striped table custom-grid']/tbody/tr["+i+"]/td[2]")).click();
				
			}*/
				
		
	}
	
	
	
	
	
	

}
