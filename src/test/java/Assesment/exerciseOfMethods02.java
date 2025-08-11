package Assesment;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import io.opentelemetry.exporter.logging.SystemOutLogRecordExporter;

public class exerciseOfMethods02 {

	public static void main(String[] args) {
		System.out.println("******Exe 1***********");
		/*1. Login and compare user
		2. Login - Check Logoff link is there message - link is there..args and logout, If invalid uername pwd
		3.Quick find - max length ki value  - 50	*/
		String user = "//span[@class='greetUser']";
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("http://122.170.14.195:8080/uth/gadgetsgallery/catalog/");
		
		String s1 = driver.findElement(By.xpath(user)).getText();
		System.out.println(s1);
		driver.findElement(By.linkText("log yourself in")).click();
		driver.findElement(By.name("email_address")).sendKeys("madhavi.panchal0610@test.com");
		driver.findElement(By.name("password")).sendKeys("unicode");
		driver.findElement(By.id("tdb1")).click();
		
		String s2 = driver.findElement(By.xpath(user)).getText();
		System.out.println(s2);
		
		if (s1.equals(s2))
		{
			System.out.println("Fail - Before Loging user and After login user should not same, Login failed");
		}
		System.out.println("Pass, Before login and after login, Welcome users are different!");
		System.out.println("____________----Exe - 3 --------___________");
		System.out.println("Find max value of Quick Find");
		String L1 = driver.findElement(By.xpath("//*[@id=\"left_sidebar\"]/div[3]/div[2]/form/input[1]")).getAttribute("maxlength");
		System.out.println("Max length is " + L1);
		
		
		
		
		
		
		
		
		
		
	}

	private static void elseif(Object println) {
		// TODO Auto-generated method stub
		
	}

}
