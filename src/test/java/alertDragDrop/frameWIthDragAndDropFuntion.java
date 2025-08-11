package alertDragDrop;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;


public class frameWIthDragAndDropFuntion {
	
	WebDriver driver;
	String URL = "https://jqueryui.com/";
	
	@BeforeTest
	public void openBrowser()
	{
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	}
	
	@Test
	public void frame() throws Exception
	{
		driver.get(URL);
		driver.findElement(By.linkText("Droppable")).click();
		WebElement iframe = driver.findElement(By.xpath("//iframe[@class='demo-frame']"));
		driver.switchTo().frame(iframe);
		
		WebElement source = driver.findElement(By.xpath("//div[@id='draggable']"));
		WebElement destination = driver.findElement(By.xpath("//div[@id='droppable']"));		
		
		Actions act = new Actions(driver);
		act.dragAndDrop(source, destination).build().perform();
		Thread.sleep(5);
		
		driver.switchTo().defaultContent();
		driver.findElement(By.linkText("Draggable")).click();
		
		
		//driver.close();
		
		
		
	}

}
