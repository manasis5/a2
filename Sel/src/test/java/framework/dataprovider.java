package framework;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class dataprovider {

	@Test(dataProvider = "getdata")
	public void bookticket(String src,String dest,String p)
	{
		System.out.println("Book tickets from "+src+" to "+dest + "\n" +" No of travellers: " +p);
	}
	@DataProvider
	public Object[][] getdata()

	{
		Object[][] obj=new Object[2][3];
		obj[0][0]="kochi";
		obj[0][1]="banglore";
		obj[0][2]="5 people";
		obj[1][1]="kochi";
		obj[1][0]="banglore";
		obj[1][2]="10 people";
		
		return obj;
		
	}
}
