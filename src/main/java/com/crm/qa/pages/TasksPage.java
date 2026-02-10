package com.crm.qa.pages;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import com.crm.qa.base.TestBase;

public class TasksPage extends TestBase{
	
	@FindBy(xpath="//div[@class='ui selection upward dropdown']/i[@class='dropdown icon']")
	WebElement actionsDropdownIcon;
	
	@FindBy(xpath="//div[@name='action']/div[@class='visible menu transition']/div/span")
	List<WebElement> dropdownOptions;
	

	
	
	public TasksPage() {
		
		PageFactory.initElements(driver, this);
		
	}
	
	public List getActionDropdown() {
		
		actionsDropdownIcon.click();
		List<String> optionNames= new ArrayList<String>();
		for(WebElement w: dropdownOptions) {
			
			System.out.println(w.getText());
			optionNames.add(w.getText());
		}
		return optionNames;
	}
	
	
	

}
