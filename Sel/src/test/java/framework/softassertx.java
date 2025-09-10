package framework;

import static org.testng.Assert.assertEquals;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class softassertx {
	@Test
	public void m1() {
		System.out.println("step1");
		System.out.println("step2");
		SoftAssert soft = new SoftAssert();
		soft.assertEquals(true, false);
		System.out.println("step3");
		System.out.println("step4");
		soft.assertAll();
		
		
	}

}
