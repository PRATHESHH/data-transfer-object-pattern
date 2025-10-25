package MyWork.AutomationWork;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.time.Duration;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FileUpload {

	public static void main(String[] args) throws InterruptedException, AWTException {

		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.foundit.in/upload");
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//div[@class='heroSection-buttonContainer_secondaryBtn__text']")).click();
		Thread.sleep(3000);
		
		//Using SendKeys() method
		//driver.findElement(By.xpath("//input[@id='file-upload']")).sendKeys("C:\\Users\\csgvs\\Downloads\\Sample Docs\\Sample Doc 1.pdf");
		
		//Using Robot class
		//driver.findElement(By.xpath("//input[@id='file-upload']")).click();
		
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeAsyncScript("arguments[0].clik()", driver.findElement(By.xpath("//input[@id='file-upload']")));
		
		//Copy the file Cntl+C
		StringSelection filepathselection=new StringSelection("C:/Users/csgvs/Downloads/Sample Docs/Sample Doc 1.pdf");
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(filepathselection, null);
		Thread.sleep(3000);
		//Past the file Cntl+V
		Robot rb=new Robot();
		rb.keyPress(KeyEvent.VK_CONTROL);
		rb.keyPress(KeyEvent.VK_V);
		rb.keyRelease(KeyEvent.VK_V);
		rb.keyRelease(KeyEvent.VK_CONTROL);
		Thread.sleep(3000);
		
		//Click on Enter key
		
		rb.keyPress(KeyEvent.VK_ENTER);
		rb.keyRelease(KeyEvent.VK_ENTER);
		
		Thread.sleep(3000);
		
	}

}
