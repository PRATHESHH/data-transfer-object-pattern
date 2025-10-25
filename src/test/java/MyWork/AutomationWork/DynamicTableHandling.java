package MyWork.AutomationWork;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DynamicTableHandling {

	public static void main(String[] args) {
		
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://practice.expandtesting.com/dynamic-table");
		driver.manage().window().maximize();
		
		List<WebElement> rows=(List<WebElement>) driver.findElement(By.xpath("//table[@class='table table-striped']/tbody/tr"));
		int rowsize=rows.size();
		for(int r=1; r<=rows.size(); r++) {
			WebElement name=driver.findElement(By.xpath("//table[@class='table table-striped']/tbody/tr["+r+"]/td["+r+"]"));
			System.out.println(name.getText());
		}
		
		
		
		driver.quit();
		

	}

}
