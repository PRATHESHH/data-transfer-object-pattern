package MyWork.AutomationWork;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class IFrames {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		//driver.get("https://ui.vision/demo/webtest/frames/");
		driver.get("https://ui.vision/demo/webtest/frames/");
		driver.manage().window().maximize();
		
		//WebElement frameElement=driver.findElement(By.xpath("//frame[@src='frame_1.html']"));
		//driver.switchTo().frame(frameElement);
		//driver.findElement(By.xpath("//*[@id=\"id1\"]/div/input")).sendKeys("Testing") ;
		
		//using Explicitwait
		WebDriverWait mywait=new WebDriverWait(driver, Duration.ofSeconds(10));
		//mywait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(By.xpath("//frame[@src='frame_1.html']")));
		mywait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(By.xpath("//frame[@src='frame_4.html']")));
		driver.findElement(By.xpath("//*[@id=\"id4\"]/div/input")).sendKeys("Testing");
		Thread.sleep(3000);
		
		driver.quit();
		

	}

}
