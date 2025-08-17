package testingframe;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TestFrame {
	
	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
//		driver.get("https://netbanking.hdfcbank.com/netbanking/");
//		driver.manage().window().maximize();
//		Thread.sleep(3000);
//		driver.switchTo().frame("login_page");//frame
//		driver.findElement(By.xpath("//input[@name='fldLoginUserId']")).sendKeys("Ajeet");	
		
		driver.get("https://letcode.in/frame");
		driver.switchTo().frame("firstFr");//iframe
		driver.findElement(By.xpath("//input[@placeholder='Enter name']")).sendKeys("Ajeet Prakash");
		Thread.sleep(3000);
		//driver switching to iframe using iframe webelement
		driver.switchTo().defaultContent();
		WebElement iFrameElement=driver.findElement(By.xpath("//iframe[contains(@src,'youtube.com/subscribe_embed?usegapi')]"));		
		driver.switchTo().frame(iFrameElement);
		
		driver.findElement(By.xpath("//span[@class='subscribe-label' and @aria-label='YouTube']")).click();
		
	}

}
