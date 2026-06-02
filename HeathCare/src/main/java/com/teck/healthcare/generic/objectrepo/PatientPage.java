package com.teck.healthcare.generic.objectrepo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import static org.openqa.selenium.support.locators.RelativeLocator.with;
import org.openqa.selenium.support.ui.Select;

import com.teck.healthcare.generic.webdriver.WebDriverUt;

public class PatientPage extends WebDriverUt{
	
	WebDriver driver;

	@FindBy(xpath = "//select[@name='form_title']")
	private WebElement titleDropdown;
	
	@FindBy(xpath = "//input[@placeholder='First Name']")
	private WebElement firstNameEdt;
	
	
	@FindBy(xpath = "//input[@placeholder='Last Name']")
	private WebElement lastNameEdt;
	
	
	@FindBy(xpath = "//input[@title='Date of Birth']")
	private WebElement dobEdt;
	
	@FindBy(xpath = "//div[@id='label_sex']/parent::div")
	private WebElement genderlabel;
	
	
	public PatientPage(){
//	li	
	}
	
	public PatientPage(WebDriver driver){
		
		this.driver=driver;
		PageFactory.initElements(driver,this);
		
	}
	
	
	public WebElement gettitleDropdown() {
		
		return titleDropdown;
	}
	
	
	public WebElement getFirstNameEdt() {
		return firstNameEdt;
	}

	
	public WebElement getlastNameEdt() {
		return lastNameEdt;
	}

	
	
	

	public void addNewPatient(String title,String fistName,String lastName,String gender,String dateofbirth) {
		
		
		selectByVisibleText(driver,titleDropdown,title);
		
		firstNameEdt.sendKeys(fistName);
		lastNameEdt.sendKeys(lastName);
		WebElement genderdropdwon=driver.findElement(with(By.tagName("select")).toRightOf(genderlabel));
		selectByVisibleText(driver, genderdropdwon, gender);
		dobEdt.sendKeys(dateofbirth);
					
	}
	
	
	
	
	
}
