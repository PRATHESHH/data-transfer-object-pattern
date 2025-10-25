package MyWork.AutomationWork;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FindNumberofBooks {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.booksbykilo.in/new-books");
		driver.manage().window().maximize();
		
		//driver.findElement(By.xpath("//a[normalize-space()='New Books']")).click();
		List<WebElement> books=driver.findElements(By.xpath("//div[@id='productsDiv']//h3"));
		System.out.println("Number of books prasent in "+ books.size());
		

	}

}
