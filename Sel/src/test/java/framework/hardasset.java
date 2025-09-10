package framework;

import org.testng.Assert;
import org.testng.annotations.Test;

public class hardasset {
	@Test
	public void m1() {
		System.out.println("step1");
		System.out.println("step2");
		Assert.assertEquals("true","false");
		System.out.println("step3");
		System.out.println("step4");
		
	}
	@Test
	public void m2() {
		String expData="qspiders";
		String actData="qspiders";
		Assert.assertEquals(expData, actData);
		
		
	}

}
