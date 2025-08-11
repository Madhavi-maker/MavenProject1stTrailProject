package module1;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;



public class Class1_TogiveRunSequence {
	
	@BeforeClass
	public void beforeClassAnnotation()
	{
		System.out.println("this is BEFORE CLASS annotaion" );
	}
	
	@BeforeMethod
	public void beforeMethodAnnotation()
	{
		System.out.println("this is BEFORE Method annotaion" );
	}
	
	@BeforeMethod
	public void aabeforeMethodAnnotation()
	{
		System.out.println("this is COPY aa BEFORE Method annotaion" );
	}
	
	@BeforeMethod
	public void abeforeMethodAnnotation2()
	{
		System.out.println("this is COPY a BEFORE Method annotaion" );
	}
	
	
	@Test(priority = 1)
	public void class1()
	{
		System.out.println("This is Class 1 of Module 1");
	}
	
	@Test(priority = 2)
	public void aclass2()
	{
		System.out.println("This is Class 2 of Module 1");

	}
	
	@AfterClass
	public void afterClassAnnotation()
	{
		System.out.println("this is AFTER CLASS annotaion" );
	}
	
	@AfterMethod
	public void AfterMethodAnnotation()
	{
		System.out.println("this is AFter Method annotaion" );
	}
}
