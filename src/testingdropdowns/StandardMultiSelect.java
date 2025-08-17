package testingdropdowns;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class StandardMultiSelect {
	
	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://demoqa.com/select-menu");
		driver.manage().window().maximize();
		Thread.sleep(3000);
		//FOR STANDARD MULTI SELECT
		WebElement element = driver.findElement(By.xpath("//select[@id='cars']"));
		Select s=new Select(element);
		List<WebElement> optionsList = s.getOptions();
		for(int i=0;i<optionsList.size();i++) {
			WebElement element2 = optionsList.get(i);
			String option = element2.getText();
			System.out.println(option);
			s.selectByVisibleText(option);
			Thread.sleep(3000);
		}
		

		
		
	}

}
