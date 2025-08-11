package getData_DDTConcept;

import java.time.Duration;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.opentelemetry.exporter.logging.SystemOutLogRecordExporter;

	public class LoginTestWithDTT {
		
		WebDriver driver;
		
		@BeforeClass
		public void LaunchURL()
		{
			driver = new ChromeDriver();
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
			
		}
	
		@Test(dataProvider="getTestData")
		public void test(String email_address, String password) throws Exception
		{
			driver.get("http://122.170.14.195:8080/uth/gadgetsgallery/catalog/index.php");
			driver.findElement(By.linkText("log yourself in")).click();
			driver.findElement(By.name("email_address")).sendKeys(email_address);
			driver.findElement(By.name("password")).sendKeys(password);
			driver.findElement(By.id("tdb1")).click();
			System.out.println(email_address +"-- and password is -->"+ password);
			
			String error="";
			try {
				error = driver.findElement(By.xpath("//td[@class='messageStackError']")).getText();
			} catch (Exception e) {
				e.printStackTrace();
			}
			if (error.isEmpty())
			{
				Thread.sleep(2000);
				driver.findElement(By.xpath("//a[text()='Log Off']")).click();
				System.out.println("Logout successfully");
				Thread.sleep(2000);
				driver.findElement(By.xpath("//a[text()='Checkout']")).click();
				Thread.sleep(2000);
				System.out.println("Checkout successfully");
			}
			else
			{
				System.out.println("Something wrong");
			}
		}
		
		@DataProvider
		public Object[][] getTestData()
		{
			Object data[][] = new Object[3][2];
			
			data[0][0] = "madhavi.panchal0610@test.com";
			data[0][1] = "unicode";
			
			data[1][0] = "madhavi.panchal0610@test.com + Incorrecr mail";
			data[1][1] = "incorrect pwd unicode";
			
			data[2][0] = "madhavi.panchal0610@test.com";
			data[2][1] = "incorrectPwd";
			
			return data;	
		}
		
		
		
		
		
		
		
		
		
		
	

}
