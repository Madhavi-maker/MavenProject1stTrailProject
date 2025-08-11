package getData_DDTConcept;  //Video name TestNG Day 3 dated 3rd July 

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataDrivenTestingConcept {
	
	@Test(dataProvider="getTestData") //Step 4, add dataProvider with name of method argument
	public void testLogicLogin(String email, String password) //Step 5, mention no of fields, we get in return
	{
		System.out.println(email +" and "+ password);
	}
	
	@DataProvider
	public Object[][] getTestData()   //Step 1 : Create DataProvider method in class where we need to use data
	{ //Step 2 Create blank 2-d Object Array
		Object data[][] = new Object[3][2];  //[3] No of combination, [2] no of fields
		
		data[0][0] = "madhavi.panchal0610@test.com";
		data[0][1] = "unicode";
		
		data[1][0] = "madhavi.panchal0610@test.com + Incorrecr mail";
		data[1][1] = "incorrect pwd unicode";
		
		data[2][0] = "madhavi.panchal0610@test.com";
		data[2][1] = "incorrectPwd";
		
		return data;  //Step 3 - return data
		
				
	}
}
