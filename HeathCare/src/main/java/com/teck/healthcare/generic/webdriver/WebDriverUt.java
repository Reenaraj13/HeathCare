package com.teck.healthcare.generic.webdriver;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WebDriverUt {
	
	
	public void waitForElementToBeClick(WebDriver driver,WebElement ele) {
		
		WebDriverWait wait= new WebDriverWait(driver,Duration.ofSeconds(30));
		
		wait.until(ExpectedConditions.elementToBeClickable(ele));
	}
	
	public void switchToTabOnUrl(WebDriver driver, String partialUrl) {
		
		Set<String>set=driver.getWindowHandles();
		Iterator<String>it=set.iterator();
		
		while(it.hasNext()) {
			
			String WindowID=it.next();
			driver.switchTo().window(WindowID);
			
			String actualUrl=driver.getCurrentUrl();
			if(actualUrl.contains(partialUrl)) {
				
				break;
			}
			
		}
		
	}
	
	
	public void selectByValue(WebDriver driver,WebElement ele,String value) {
		
		Select sct= new Select(ele);
		sct.selectByValue(value);	
	}
	

	public void selectByIndex(WebDriver driver,WebElement ele,int num) {
		
		Select sct= new Select(ele);
		sct.selectByIndex(num);	
	}
	
	public void selectByVisibleText(WebDriver driver,WebElement ele,String text) {
		
		Select sct= new Select(ele);
		sct.selectByVisibleText(text);	
	}
	
	public void waitForVisibilityOfElementLocated(WebDriver driver,String ele) {
		WebDriverWait wait= new WebDriverWait(driver,Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(ele)));
	}
	
	public void moveToElement(WebDriver driver,WebElement ele) {
		
		Actions act= new Actions(driver);
		act.moveToElement(ele).click().perform();
	}
	
	

	
}
