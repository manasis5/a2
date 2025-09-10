package automate;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class cssselector {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver drive=new ChromeDriver();
		drive.get("https://www.saucedemo.com/v1");
		
		//syntax1
		
//		drive.findElement(By.cssSelector("[data-test='username']")).sendKeys("standard_user");
//		drive.findElement(By.cssSelector("[data-test='password']")).sendKeys("secret_sauce");
//		drive.findElement(By.cssSelector("[value='LOGIN']")).click();
//		
		//syntax2
		
//		drive.findElement(By.cssSelector("input[type='password']")).sendKeys("secret_sauce");
//		drive.findElement(By.cssSelector("input[type='text']")).sendKeys("standard_user");
//		drive.findElement(By.cssSelector("input[type='submit']")).click();
		
		//syntax3
		
//		drive.findElement(By.cssSelector("#password")).sendKeys("secret_sauce");
//		drive.findElement(By.cssSelector("#user-name")).sendKeys("standard_user");
//		drive.findElement(By.cssSelector("#login-button")).click();
//		
		//syntax4
		
	    drive.findElement(By.cssSelector("input#password")).sendKeys("secret_sauce");
		drive.findElement(By.cssSelector("input#user-name")).sendKeys("standard_user");
//		drive.findElement(By.cssSelector("input#login-button")).click();
		
		//syntax5
		//drive.findElement(By.cssSelector(".btn_action")).click();
		
		//syntax6
		drive.findElement(By.cssSelector("input.btn_action")).click();
		
		
		
		
		
	}

}
