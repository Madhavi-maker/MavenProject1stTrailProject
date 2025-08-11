package alertDragDrop;

import java.time.Duration;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class AlertWindow {
	
	WebDriver driver;
	@BeforeTest
	public void openBrowser()
	{
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	}
	
	@Test
	public void link() throws Exception
	{
		driver.get("http://122.170.14.195:8080/uth/gadgetsgallery/catalog/");
		driver.findElement(By.linkText("create an account")).click();
		driver.findElement(By.xpath("//button[@id='tdb1']")).click();
		Alert alert = driver.switchTo().alert();
		Thread.sleep(2000);
		String alertText = alert.getText();
		
		System.out.println("Alert message is --> "  + alertText);
		Thread.sleep(2000);
		alert.accept(); //To accept the value like OK,accept,True
		//alert.dismiss();
		
		driver.findElement(By.xpath("//input[@type='text']")).sendKeys("Madhavi");
		driver.close();
	}
	

}
