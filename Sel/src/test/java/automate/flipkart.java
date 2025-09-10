package automate;

import org.openqa.selenium.By;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class flipkart {

	public static void main(String[] args) throws Throwable {
		WebDriver drive=new ChromeDriver();
		drive.get("https://www.flipkart.com/");
		drive.findElement(By.cssSelector("input[type='text']")).sendKeys("PUMA");
	Thread.sleep(1000);
		drive.findElement(By.cssSelector("[type='submit']")).click();
		drive.findElement(By.cssSelector("[data-id='SFFGZHC9KVGUN7QG']")).click();
		

	}

}
