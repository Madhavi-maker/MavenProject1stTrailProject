package webElement_Methods;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class isEnabled {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("http://122.170.14.195:8080/uth/gadgetsgallery/catalog/");
		driver.findElement(By.linkText("create an account")).click();
		driver.findElement(By.xpath("//input[@type='radio'][@value='f']")).click();	// need to understand the concept	
		driver.findElement(By.name("firstname")).sendKeys("Madhavi");
		driver.findElement(By.name("lastname")).sendKeys("panchal");
		driver.findElement(By.id("dob")).sendKeys("06/10/1991");
		driver.findElement(By.name("email_address")).sendKeys("madhavi.panchal0610@test.com");
		JavascriptExecutor js1 = (JavascriptExecutor) driver; //Scroll by 1000 when directly run 2nd exe else 500 is ok
		js1.executeScript("window.scrollBy(0,1000);");
		driver.findElement(By.name("company")).sendKeys("ABC");
		driver.findElement(By.name("street_address")).sendKeys("A-123");
		driver.findElement(By.name("suburb")).sendKeys("Test Address, Test Colony");
		driver.findElement(By.name("postcode")).sendKeys("234567");
		driver.findElement(By.name("city")).sendKeys("Test City");
		driver.findElement(By.name("state")).sendKeys("Gujarat");
		
		WebElement ctry = driver.findElement(By.name("country"));
		Select country = new Select(ctry);
		country.selectByContainsVisibleText("India");
		
		JavascriptExecutor js2 = (JavascriptExecutor) driver; //Scroll down
		js2.executeScript("window.scrollBy(0,500);");
		
		driver.findElement(By.name("telephone")).sendKeys("3333333333");
		driver.findElement(By.name("fax")).sendKeys("FAXNO");
		
		boolean b4 = driver.findElement(By.xpath("//*[@id=\"content\"]/div[2]/form/div/div[5]/table/tbody/tr[3]/td[2]/input")).isEnabled();
		System.out.println(b4);
		
		driver.findElement(By.xpath("//*[@id=\"content\"]/div[2]/form/div/div[5]/table/tbody/tr[3]/td[2]/input")).click();
		
		boolean aft = driver.findElement(By.xpath("//*[@id=\"content\"]/div[2]/form/div/div[5]/table/tbody/tr[3]/td[2]/input")).isEnabled();
		System.out.println(aft);
			

	}

}
