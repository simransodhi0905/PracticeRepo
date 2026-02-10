package com.crm.qa.pages;

import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.crm.qa.base.TestBase;
import com.crm.qa.util.TestUtil;

public class ProfilePage extends TestBase {
	
	@FindBy (css=".user-display")
	WebElement userName;
	
	@FindBy(linkText="/contacts")
	WebElement contactBtn;
	
	@FindBy(xpath="//a[@href=\"/contacts\"]/following-sibling::button")
	WebElement addContactBtn;
	
	@FindBy(xpath="//a[@href='/contacts']")
	WebElement contactLink;
	
	@FindBy(xpath="//a[@href='/tasks']")
	WebElement tasksList;
	
	@FindBy(xpath="//div[@class='menu-item-wrapper']/a/span")
	List<WebElement> menuItems;
	
	public ProfilePage() {
		
		PageFactory.initElements(driver, this);
		
	}
	
	public String validateUsername() {
		
		String user= userName.getText();
		return user;
		
	}
	
	public ContactsPage viewContactsList() {
		
		Actions action = new Actions(driver);
		action.moveToElement(contactLink).build().perform();
		contactLink.click();
		//TestUtil.clickOn(3, contactLink);
		return new ContactsPage();
		
	}
	
	public  ContactsPage goToContactsPage() {
		
		Actions action = new Actions(driver);
		action.moveToElement(addContactBtn).build().perform();
		addContactBtn.click();
		return new ContactsPage();	
	}
	
	public TasksPage viewTasksList() {
		
		Actions action = new Actions(driver);
		action.moveToElement(tasksList).build().perform();
		tasksList.click();
		//TestUtil.clickOn(3, contactLink);
		return new TasksPage();
		
	}
	
	public List<WebElement> getMenuItems() {
		
		for(WebElement element: menuItems)
			System.out.println(element.getText());
		
		return menuItems;
		
		
	}
	
		
	
	

}
