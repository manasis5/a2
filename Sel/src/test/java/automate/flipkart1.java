package automate;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class flipkart1 {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.flipkart.com/");
		driver.manage().window().maximize();
		
		driver.findElement(By.cssSelector("[placeholder='Search for Products, Brands and More']")).sendKeys("iphone");
		driver.findElement(By.cssSelector("[type='submit']")).click();
		List<WebElement> iphone = driver.findElements(By.xpath("//div[@class='KzDlHZ']"));
		List<WebElement> price = driver.findElements(By.xpath("//div[@class='Nx9bqj _4b5DiR']"));
		for(int i=0;i<iphone.size();i++)
		{
			System.out.println(iphone.get(i).getText() + price.get(i).getText());
			}
		
	}
		

	
		
	
	}
