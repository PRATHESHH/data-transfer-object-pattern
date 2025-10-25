package MyWork.AutomationWork;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AlertsHandle {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		//Simple Alert
		//driver.findElement(By.id("alertBtn")).click();
		//Confirmation Alert
		//driver.findElement(By.id("confirmBtn")).click();
		//Prompt Alert
		driver.findElement(By.id("promptBtn")).click();
		Thread.sleep(3000);
		
		//Switch to method
		//Alert alert=driver.switchTo().alert();
		//alert.accept();
		
		//WebDriver wait method
		//WebDriverWait mywait=new WebDriverWait(driver, Duration.ofSeconds(10));
		//Alert alert=mywait.until(ExpectedConditions.alertIsPresent());
		//alert.accept();
		//alert.dismiss();
		
		//JavaScriptExcecutor method
		JavascriptExecutor js=(JavascriptExecutor)driver;
		try {
			js.executeScript("window.alert=function{}");
			
		}catch (Exception e) {
			
		}

	}

}
