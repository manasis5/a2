package automate;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class locator4 {

	public static void main(String[] args) {
		WebDriver drive=new ChromeDriver();
		drive.get("https://www.flipkart.com/");
		drive.findElement(By.xpath("//input[@placeholder='Search for Products, Brands and More']")).sendKeys("seed");
		

	}

}
