package webElement_Methods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class isDisplayed {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("http://122.170.14.195:8080/uth/gadgetsgallery/catalog/");
		driver.findElement(By.linkText("log yourself in")).click();
		driver.findElement(By.name("email_address")).sendKeys("madhavi.panchal0610@test.com");
		driver.findElement(By.name("password")).sendKeys("unicode");
		driver.findElement(By.id("tdb1")).click();
		
		//Get the text of user login name
      String s1= driver.findElement(By.xpath("//*[@id=\"content\"]/div[2]/div/div[1]/span")).getText();
	
			
	System.out.println(s1);
		

	}

}
