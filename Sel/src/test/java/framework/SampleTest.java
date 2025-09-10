package framework;

import org.testng.annotations.Ignore;
import org.testng.annotations.Test;
//@Test
public class SampleTest {
//	@Test(priority=0) 
//	public void createcontact()
//	{
//		System.out.println("contact created");
//	}
//	@Test (dependsOnMethods = "createcontact")                     //(enabled = false)
//	public void modify()
//	{
//		System.out.println("content modified");
//	}
//
//	@Test (priority=1)//(dependsOnMethods = {"createcontact","modify"})
//	//@Ignore
//	public void delete() 
//	{
//		System.out.println("content deleted");
//	}
	//.........................................................................................................
	//same set of data executing multiple time
	@Test(invocationCount = 3)
	public void createcontact()
	{
		System.out.println("contact created");
	}
	@Test                     
	public void modify()
	{
		System.out.println("content modified");
	}

	@Test 
	//@Ignore
	public void delete() 
	{
		System.out.println("content deleted");
	}
	
	//different  set of data execurting multiple times
	
	//...........................................................................................................
	
}
