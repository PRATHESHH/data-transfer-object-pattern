package MyWork.AutomationWork;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SelectDropdown {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		//Sorted
		//Select dropdown=new Select(driver.findElement(By.xpath("//select[@id='animals']")));
		
		//un sorted
		Select dropdown=new Select(driver.findElement(By.xpath("//select[@id='colors']")));
		
		ArrayList originallist=new ArrayList();
		ArrayList templist=new ArrayList();
		
		List<WebElement> options=dropdown.getOptions();
		
		for(WebElement option:options) {
			originallist.add(option.getText());
			templist.add(option.getText());
		}
		System.out.println("Before sorting....");
		System.out.println("Original list"+originallist);
		System.out.println("Temp List"+templist);
		
		Collections.sort(templist);
		System.out.println("After sorting....");
		System.out.println("Original list"+originallist);
		System.out.println("Temp List"+templist);
		driver.quit();		
		
		if(originallist.equals(templist)) {
			System.out.println("LIst box is sorted");
		}else {
			System.out.println("list box is not sorted");
		}

	}

}
