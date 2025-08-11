package Assesment;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class exerciseOfMethods01 {
	public static void main(String[] args) throws InterruptedException {
		/*System.out.println("****Exec 1 *********");		
		 //madhavi.panchal0610@test.com //pwd : unicode
		 //3333333333, http://122.170.14.195:8080/uth/gadgetsgallery/catalog/
		 // A-123, Test Address, Test Colony
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("http://122.170.14.195:8080/uth/gadgetsgallery/catalog/index.php");
		driver.findElement(By.linkText("log yourself in")).click();
		driver.findElement(By.name("email_address")).sendKeys("madhavi.panchal0610@test.com");
		driver.findElement(By.name("password")).sendKeys("unicode");
		driver.findElement(By.id("tdb1")).click();
		
		//Scroll to reach at Currency		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0, 500);");  // Scrolls down 500 pixels
				
		WebElement Cty1 = driver.findElement(By.name("currency")); 
		Select sel1 = new Select(Cty1);
		sel1.selectByContainsVisibleText("Euro"); 
		WebElement Cty = driver.findElement(By.name("manufacturers_id")); 
		Select sel = new Select(Cty);
		sel.selectByContainsVisibleText("99600");
		Thread.sleep(5000);
		driver.close();
		*/
		System.out.println("Exec 2 - add fields only");
		WebDriver driver1 = new ChromeDriver();
		driver1.manage().window().maximize();
		driver1.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
		driver1.get("http://122.170.14.195:8080/uth/gadgetsgallery/catalog/index.php");
		driver1.findElement(By.linkText("create an account")).click();
		
		driver1.findElement(By.xpath("//input[@type='radio'][@value='f']")).click();	// need to understand the concept	
		
		driver1.findElement(By.name("firstname")).sendKeys("Madhavi");
		driver1.findElement(By.name("lastname")).sendKeys("panchal");
		driver1.findElement(By.id("dob")).sendKeys("06/10/1991");
		driver1.findElement(By.name("email_address")).sendKeys("madhavi.panchal0610@test.com");
		
		JavascriptExecutor js1 = (JavascriptExecutor) driver1; //Scroll by 1000 when directly run 2nd exe else 500 is ok
		js1.executeScript("window.scrollBy(0,1000);");
		driver1.findElement(By.name("company")).sendKeys("ABC");
		driver1.findElement(By.name("street_address")).sendKeys("A-123");
		driver1.findElement(By.name("suburb")).sendKeys("Test Address, Test Colony");
		driver1.findElement(By.name("postcode")).sendKeys("234567");
		driver1.findElement(By.name("city")).sendKeys("Test City");
		driver1.findElement(By.name("state")).sendKeys("Gujarat");
		
		WebElement ctry = driver1.findElement(By.name("country"));
		Select country = new Select(ctry);
		country.selectByContainsVisibleText("India");
		
		JavascriptExecutor js2 = (JavascriptExecutor) driver1; //Scroll down
		js2.executeScript("window.scrollBy(0,500);");
		
		driver1.findElement(By.name("telephone")).sendKeys("3333333333");
		driver1.findElement(By.name("fax")).sendKeys("FAXNO");
		driver1.findElement(By.name("newsletter")).click();
		driver1.findElement(By.name("password")).sendKeys("password");
		driver1.findElement(By.name("confirmation")).sendKeys("password");
	}
}
