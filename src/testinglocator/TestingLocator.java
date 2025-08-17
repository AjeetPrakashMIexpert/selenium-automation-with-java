package testinglocator;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TestingLocator {
	
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.navigate().to("https://www.facebook.com/");
		WebElement userid = driver.findElement(By.id("email"));
		userid.sendKeys("ajeetprakash");
		WebElement password = driver.findElement(By.id("pass"));
		Thread.sleep(3000);
		password.sendKeys("1234");
		driver.findElement(By.name("login")).click();
		Thread.sleep(3000);
		driver.navigate().back();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//a[contains(text(),'Create a Page')]")).click();
		
	}

}
