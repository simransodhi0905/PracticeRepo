package com.crm.qa.base;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.events.EventFiringDecorator;

import com.crm.qa.util.MyWebDriverListener;
import com.crm.qa.util.TestUtil;

public class TestBase {
	
	public static WebDriver driver;
	public static Properties properties;
    private final String propertyFilePath = "src/main/java/com/crm/qa/config/config.properties"; // Update the path as needed
	
	public TestBase() {
        try (FileInputStream inputStream = new FileInputStream(propertyFilePath)) {
            properties = new Properties();
            properties.load(inputStream);
        } catch (IOException e) {
            e.printStackTrace();
            throw new RuntimeException("Configuration.properties not found at " + propertyFilePath);
        }
		
	}
	
	public static void  initialization() {
        String browserName = properties.getProperty("browser");
        String url = properties.getProperty("url");
        if (browserName.equals("chrome") )
        		driver= new ChromeDriver();
        else throw new RuntimeException("browser not specified in the config.properties file.");
        
     // Create an instance of the event listener
        MyWebDriverListener eventListener = new MyWebDriverListener();

        // Wrap the WebDriver instance with the EventFiringDecorator to listen to events
        WebDriver decoratedDriver = new EventFiringDecorator<>(eventListener).decorate(driver);
        driver = decoratedDriver;

    
	   driver.manage().window().maximize();
	   driver.get(url);
	   driver.manage().deleteAllCookies();
	   driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(TestUtil.PAGE_LOAD_TIMEOUT));
	   driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(TestUtil.IMPLICIT_WAIT));
	   
   }
  
    
    
    
    

}
