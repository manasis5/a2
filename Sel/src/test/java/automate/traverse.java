package automate;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class traverse {

	public static void main(String args[])
	{
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.flipkart.com/");
		driver.findElement(By.cssSelector("[placeholder='Search for Products, Brands and More']")).sendKeys("iphone");
		driver.findElement(By.cssSelector("[type='submit']")).click();
		String i = driver.findElement(By.xpath("//div[text()='Apple iPhone 15 (Black, 128 GB)']/../../div[2]/div[1]/div[1]/div[1]")).getText();
		System.out.println(i);
	}
}

//print total points