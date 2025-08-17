package testingalert;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class TestAlert {
	
	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://letcode.in/alert");
		driver.manage().window().maximize();
		Thread.sleep(3000);

		driver.findElement(By.xpath("//button[contains(text(),'Simple Alert')]")).click();
		Alert al=driver.switchTo().alert();
		System.out.println(al.getText());
		al.accept();
		
		driver.findElement(By.xpath("//button[contains(text(),'Confirm Alert')]")).click();
		System.out.println(al.getText());
		al.accept();
		driver.findElement(By.xpath("//button[contains(text(),'Confirm Alert')]")).click();
		al.dismiss();

		driver.findElement(By.xpath("//button[contains(text(),'Prompt Alert')]")).click();
		System.out.println(al.getText());
		al.dismiss();
		driver.findElement(By.xpath("//button[contains(text(),'Prompt Alert')]")).click();
		al.accept();
		driver.findElement(By.xpath("//button[contains(text(),'Prompt Alert')]")).click();
		al.sendKeys("Hi Ajeet");	
		al.accept();
		
		driver.findElement(By.xpath("//button[contains(text(),'Modern Alert')]")).click();
		driver.findElement(By.xpath("//button[@class='modal-close is-large']")).click();
		
	}
}
