package practice;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class AssertExamples {
	
	WebDriver driver;
	
	@BeforeClass
	public void setup()
	{
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
		driver.get("http://122.170.14.195:8080/uth/gadgetsgallery/catalog/index.php");
	}
	

	@Test(enabled=false)
	public void hardAssert()
	{
		String expectedTitle = "Gadgets gallery";
		String currentTitle = driver.getTitle();
		
		Assert.assertEquals(currentTitle.toLowerCase(), expectedTitle.toLowerCase());
		Assert.assertEquals(currentTitle.toLowerCase(), expectedTitle.toLowerCase(),"Both Lower");
		Assert.assertEquals(currentTitle.toLowerCase(), expectedTitle.toUpperCase(), "Lower & Upper");
		Assert.assertEquals(currentTitle.toUpperCase(), expectedTitle.toLowerCase(), "Upper & Lower" );
		Assert.assertEquals(currentTitle.toUpperCase(), expectedTitle.toUpperCase(), "Upper & Upper");
	}
	
	@Test
	public void softAssert()
	{
		SoftAssert sa = new SoftAssert();
		
		
		
		String expectedTitle = "Gadgets gallery";
		String currentTitle = driver.getTitle();
		
		sa.assertEquals(currentTitle.toLowerCase(), expectedTitle.toLowerCase(),"Both Lower");
		sa.assertEquals(currentTitle.toLowerCase(), expectedTitle.toUpperCase(), "Lower & Upper");
		sa.assertEquals(currentTitle.toUpperCase(), expectedTitle.toLowerCase(), "Upper & Lower" );
		sa.assertEquals(currentTitle.toUpperCase(), expectedTitle.toUpperCase(), "Upper & Upper");
		sa.assertEquals(currentTitle, expectedTitle, "At Actual case");
		sa.assertAll();
		
	}

}
