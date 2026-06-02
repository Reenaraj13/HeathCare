package practice;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.teck.healthcare.generic.objectrepo.LoginPage;

public class Test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver= new ChromeDriver();
		
		driver.get("https://demo.openemr.io/openemr");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.id("authUser")).sendKeys("admin");
		driver.findElement(By.xpath("//input[@type='password']")).sendKeys("pass");
		
//		
		
		driver.findElement(By.xpath("//button[text()='Login']")).click();
		

        WebDriverWait wait = new WebDriverWait(driver,
                Duration.ofSeconds(20));

        WebElement patient = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//div[text()='Patient']")));

        Actions act = new Actions(driver);

        act.moveToElement(patient).click().perform();
        
        List<WebElement>list=driver.findElements(By.xpath("//ul[@name='menuEntries']/li"));
        String expect="New/Search";
       ;
        for(WebElement menu:list) {
        	
        	String actual=menu.getText();
        	if(actual.equals(expect)) {
        		
        		menu.click();
        		
        	}
        	
        }
		
	}

}
