package automateregisterpage;



import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class AutomateRegisterPage {
	
	public static void main(String[] args) throws InterruptedException, IOException {
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://demo.automationtesting.in/Register.html");
		driver.manage().window().maximize();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//input[@ng-model='FirstName']")).sendKeys("Ajeet");
		driver.findElement(By.xpath("//input[@ng-model='LastName']")).sendKeys("Prakash");
		driver.findElement(By.xpath("//textarea[@ng-model='Adress']")).sendKeys("Rajendra Nagar,Nawada");
		driver.findElement(By.xpath("//input[@ng-model='EmailAdress']")).sendKeys("nobleprizewinners@gmail.com");
		driver.findElement(By.xpath("//input[@ng-model='Phone']")).sendKeys("9626344519");
		driver.findElement(By.xpath("//input[@ng-model='radiovalue']")).click();
		driver.findElement(By.id("checkbox2")).click();
		driver.findElement(By.id("checkbox1")).click();
		
		WebElement element = driver.findElement(By.xpath("//div[@id='msdd']"));
		element.click();
		driver.findElement(By.xpath("//ul[contains(@class,'ui-corner-all')]/li/a[text()='Hindi']")).click();
		driver.findElement(By.xpath("//ul[contains(@class,'ui-corner-all')]/li/a[text()='English']")).click();
	
		WebElement element2 = driver.findElement(By.id("Skills"));
		Select s2=new Select(element2);
		s2.selectByVisibleText("Java");
		System.out.println(driver.findElement(By.xpath("//select[@ng-model='country']")).getText());
		WebElement element3 = driver.findElement(By.id("country"));
		Select s3=new Select(element3);
		s3.selectByVisibleText("India");
		WebElement element4 = driver.findElement(By.id("yearbox"));
		Select s4=new Select(element4);
		s4.selectByVisibleText("1991");
		
		WebElement element5 = driver.findElement(By.xpath("//select[@ng-model='monthbox']"));
		Select s5=new Select(element5);
		s5.selectByVisibleText("April");
		
		WebElement element6 = driver.findElement(By.xpath("//select[@ng-model='daybox']"));
		Select s6=new Select(element6);
		s6.selectByVisibleText("26");
		
		driver.findElement(By.id("firstpassword")).sendKeys("1234");
		driver.findElement(By.id("secondpassword")).sendKeys("1234");
		
		TakesScreenshot pic=(TakesScreenshot) driver;
		File src=pic.getScreenshotAs(OutputType.FILE);
		File dest= new File("C:\\Users\\noble\\Downloads\\image.jpeg");
		FileUtils.copyFile(src, dest);
		
		driver.findElement(By.id("submitbtn")).click();
		
	}

}
