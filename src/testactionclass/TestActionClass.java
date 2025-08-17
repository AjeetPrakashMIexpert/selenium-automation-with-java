package testactionclass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;


public class TestActionClass {
	
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver =new ChromeDriver();
//		driver.navigate().to("https://www.amazon.in/");
//		driver.manage().window().maximize();
//		Thread.sleep(3000);
//		WebElement element = driver.findElement(By.xpath("//span[contains(text(),'Account & Lists')]"));
//		Actions a=new Actions(driver);
//		a.moveToElement(element).perform();//move to element and perform method in action class
//		Thread.sleep(3000);
//		driver.findElement(By.xpath("//span[contains(text(),'Your Orders')]")).click();
		
		
//		driver.navigate().to("https://demo.guru99.com/test/drag_drop.html");
//		driver.manage().window().maximize();
//		WebElement src = driver.findElement(By.xpath("//a[contains(text(),'BANK')]"));
//		WebElement dest = driver.findElement(By.xpath("//ol[@id='bank']"));
//		Actions a=new Actions(driver);
//		Thread.sleep(4000);
//		a.dragAndDrop(src, dest).perform();// drag and drop method
		
//		double click using actions class
		driver.navigate().to("https://demo.guru99.com/test/simple_context_menu.html");
		driver.manage().window().maximize();
		WebElement element = driver.findElement(By.xpath("//button[contains(text(),'Double-Click Me To See Alert')]"));
		Actions a=new Actions(driver);
		a.doubleClick(element).perform();
		

		
//		right click also known as context click using actions class
		driver.navigate().to("https://demo.guru99.com/test/simple_context_menu.html");
		driver.manage().window().maximize();
		WebElement element2 = driver.findElement(By.xpath("//span[contains(text(),'right click me')]"));		
		Actions a2=new Actions(driver);
		a2.contextClick(element2).perform();
		
	}

}
