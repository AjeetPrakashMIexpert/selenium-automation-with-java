package takingscreenshot;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class TakeScreenshot {
	
	public static void main(String[] args) throws IOException {
		
		WebDriver driver=new ChromeDriver();
		String url="https://www.google.com/search?sca_esv=764388d8aea36402&sxsrf=AE3TifNtLhSwzz-rzIfAspsbL8lL-4_-3A:1754570475720&q=shiv+bhagwan&uds=AOm0WdE2fekQnsyfYEw8JPYozOKzK1hZ3CfktMoccptwrRjUfK7_tDJoK_SADiHTEzmCMmL4sXMMvKBNGJSXTLu9aFnn9qosuPIxK3pSIniaVaD52QFvZOz9k-VOfmLAlxVV43tLG4QNE--zXjinjb8VX3ggEJ9PRA&udm=2&sa=X&ved=2ahUKEwjLgcGv3PiOAxV1xjgGHZGQBkcQxKsJKAV6BQinARAB&ictx=0&biw=1440&bih=765&dpr=2";
		driver.get(url);
		driver.manage().window().maximize();
		
		TakesScreenshot ts= (TakesScreenshot)driver;
		File s= ts.getScreenshotAs(OutputType.FILE);
		File d= new File("C:\\Users\\noble\\Downloads\\pic.png");
		FileUtils.copyFile(s,d);

		
	}
	

	

}
