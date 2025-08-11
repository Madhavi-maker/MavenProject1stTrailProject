package getData_DDTConcept;

import java.time.Duration;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.opentelemetry.exporter.logging.SystemOutLogRecordExporter;

	public class LoginTestWithDTTDryRun {
		
		
		@BeforeTest
		public void LaunchURL()
		{
				
		}
	
		@Test(dataProvider="getTestData")
		public void test(String email_address, String password) throws Exception
		{
			
			System.out.println(email_address +"-- and password is -->"+ password);

			
			
		//		System.out.println(email_address +"-- and password is -->"+ password);
			Thread.sleep(2000);
			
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
		
		
		
		
		
		public static void main(String[] args) {
			
			
			
			int a=10;
			
			int b=0;
			int c = 0;
			try {
				 c=10/b;
			} catch (Exception e) {
				
				e.printStackTrace();
			}
			
			
			
			System.out.println(c);
			
			
		}
		
		
		
		
	

}
