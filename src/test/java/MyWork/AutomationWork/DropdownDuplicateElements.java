package MyWork.AutomationWork;

import java.util.HashSet;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropdownDuplicateElements {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		WebElement listboxElement=driver.findElement(By.xpath("//select[@id='colors']"));
		//WebElement listboxElement=driver.findElement(By.xpath("//select[@id='animals']"));
		Select listbox=new Select(listboxElement);
		
		Set<String> uniqOptions=new HashSet<String>();
		boolean flag=false;
		
		for(WebElement option:listbox.getOptions()) {
			String optionText=option.getText();
			
			if(!uniqOptions.add(optionText)) {
				System.out.println("Duplicate Option Text "+optionText);
				flag=true;
			}
		}
		if(!flag) {
			System.out.println("No Duplicates Found");
		}
		driver.quit();

	}

}
