package testingdropdowns;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SingleSelectDropdown {
	
	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://letcode.in/dropdowns");
		driver.manage().window().maximize();
		Thread.sleep(3000);
		
		WebElement element = driver.findElement(By.id("fruits"));
		Select s=new Select(element);
		s.selectByIndex(2);
		Thread.sleep(3000);
		s.selectByValue("0");
		Thread.sleep(3000);
		s.selectByVisibleText("Pine Apple");
		
		List<WebElement> list = s.getOptions();
		
		for(int i=0;i<list.size();i++) {
			WebElement element2 = list.get(i);
			String val=element2.getText();
			System.out.println(val);
			Thread.sleep(3000);
			}

	}
}
