package webElement_Methods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetAttribute {

	public static void main(String[] args) {
		
		
		String dir = System.getProperty("user.dir");
		System.out.println(dir);

		
		
		
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("http://122.170.14.195:8080/uth/gadgetsgallery/catalog/");
		driver.findElement(By.linkText("log yourself in")).click();
		driver.findElement(By.name("email_address")).sendKeys("madhavi.panchal0610@test.com");
		driver.findElement(By.name("password")).sendKeys("unicode");
		driver.findElement(By.id("tdb1")).click();
		String maxlength = driver.findElement(By.xpath("//*[@id=\"left_sidebar\"]/div[3]/div[2]/form/input[1]")).getAttribute("maxlength");
		System.out.println(maxlength);

	}

}
