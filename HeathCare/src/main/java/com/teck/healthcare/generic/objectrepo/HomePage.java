package com.teck.healthcare.generic.objectrepo;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.teck.healthcare.generic.webdriver.WebDriverUt;

public class HomePage extends WebDriverUt{
	 
	WebDriver driver;
	
	@FindBy(linkText="Login / Signup")
	private WebElement loginSignup;
	
	String patient = "//div[text()='Patient']";
	
	@FindBy(xpath = "//div[text()='New/Search']")
	private WebElement newSearchedt;
	
	public HomePage(){
		//Li
	}
	
	
	public HomePage(WebDriver driver){
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	public WebElement getloginSignup() {
		
		return loginSignup;
	}
	
	
	public void clickOnPatientModule() {
		waitForVisibilityOfElementLocated(driver,patient);
		WebElement patientModule=driver.findElement(By.xpath(patient));
		patientModule.click();
		moveToElement(driver, newSearchedt);
		
		
		}
		
}
	
	
