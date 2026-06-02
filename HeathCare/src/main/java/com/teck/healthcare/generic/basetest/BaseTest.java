package com.teck.healthcare.generic.basetest;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

import com.teck.healthcare.generic.excelutility.ExcelUtility;
import com.teck.healthcare.generic.fileutlity.PropertyFile;
import com.teck.healthcare.generic.objectrepo.LoginPage;

public class BaseTest {

	
	public WebDriver driver;		
	public PropertyFile pfu= new PropertyFile();	
	public ExcelUtility eUtl= new ExcelUtility();
	
			
	@BeforeSuite
	public void beforeSuiteCf() {

	
	}
	
	@BeforeTest
	public void beforeTestCf() {}
	
	@BeforeClass
	public void beforeClassCf() throws IOException {
		
		String browser=pfu.getDataFromPropertyFile("browser");
		if(browser.equalsIgnoreCase("chrome")) {
			
			ChromeOptions options= new ChromeOptions();
			
			options.addArguments("--disable-notifications");
	        options.addArguments("--disable-save-password-bubble");
	        options.addArguments("--disable-infobars");
			
			Map<String, Object>prefs=new HashMap<>();
			prefs.put("credentials_enable_service",false);
			prefs.put("profile.password_manager_enabled", false);
			prefs.put("profile.password_manager_leak_detection", false);
			
			options.setExperimentalOption("prefs", prefs);

			
	        driver=new ChromeDriver(options);
		}else if(browser.equalsIgnoreCase("firefox")){
			
			driver=new FirefoxDriver();	
		}else if(browser.equalsIgnoreCase("edge")) {
			
			  driver = new EdgeDriver();
		} else {

	        driver = new ChromeDriver();
	    } 
		
	}
	
	@BeforeMethod
	public void beforeMethodCf() throws Exception {

		String url=pfu.getDataFromPropertyFile("url");
		String userName=pfu.getDataFromPropertyFile("Username");
		String passWord=pfu.getDataFromPropertyFile("Password");
		LoginPage lp= new LoginPage(driver);
		lp.loginToApp(url, userName, passWord);
		
		System.out.println("=====LoginToApp successful====");
	
	}
	
	
	@AfterMethod
	public void afterMethodCf() {

	
	}
	
	
	@AfterClass
	public void afterClassCf() {

	
	}
	
	
	
	
	@AfterTest
	public void afterTestCf() {

	
	}
	
	@AfterSuite
	public void afterSuiteCf() {

	
	}
	
	
}
