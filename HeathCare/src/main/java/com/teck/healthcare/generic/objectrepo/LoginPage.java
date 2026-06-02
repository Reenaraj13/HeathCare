package com.teck.healthcare.generic.objectrepo;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.teck.healthcare.generic.webdriver.WebDriverUt;

public final class LoginPage extends WebDriverUt {

	WebDriver driver;
	
	@FindBy(id="authUser")
	private WebElement username;
	@FindBy(xpath="//input[@type='password']")
	private WebElement password;
	
	@FindBy(xpath="//button[text()='Login']")
	private WebElement loginBtn;
	
//	constructor
	public LoginPage(){
//		l.i
	}
	
//	
	public LoginPage(WebDriver driver){
		
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	
	

	
	
//	Business methods
	
	public void loginToApp(String url,String userName,String passWord ) {
		
//		launching url
		driver.get(url);
		
//		maximize window
		driver.manage().window().maximize();
		
//		Wait for all element 
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		
		username.sendKeys(userName);
		password.sendKeys(passWord);
		loginBtn.click();
		
	}
	
	
	
	
	
	
}
