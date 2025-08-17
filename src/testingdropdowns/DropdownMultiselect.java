package testingdropdowns;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class DropdownMultiselect {
	
	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://demo.automationtesting.in/Register.html");
		driver.manage().window().maximize();
		Thread.sleep(3000);
		driver.findElement(By.id("msdd")).click();
		List<WebElement> element = driver.findElements(By.xpath("//ul[contains(@class,'ui-corner-all')]/li/a"));
			
		JavascriptExecutor js = (JavascriptExecutor) driver;
		
		for (WebElement option : element) {
            String lang = option.getText().trim();
            if (!lang.isEmpty()) {
                js.executeScript("arguments[0].scrollIntoView(true);", option);
                js.executeScript("arguments[0].click();", option);
                Thread.sleep(300); // Wait for UI update
                System.out.println("Selected: " + lang);
            }
        }
		
		
	}

}
