package automate;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class xpathmultiple {

	public static void main(String[] args) throws Throwable {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.flipkart.com/");
		driver.findElement(By.xpath("//input[@type='text' and @autocomplete='off']")).sendKeys("Puma shoes"); 
		driver.findElement(By.xpath("//button[@type='submit' or @class='_2iLD__']")).click();
		driver.findElement(By.xpath("//div[@data-id='SHOFUFGSYPNG8ZJX'  and @style='width: 25%;']")).click();
		Thread.sleep(2000);
//		driver.findElement(By.xpath("//button[contains(@class,'QqFHMw vslbG+ In9uk2') or text()='Add to cart']")).click(); 
		driver.findElement(By.cssSelector("[class='NwyjNT']")).click();
		
		//html[@an='av' and/or @an='av']
		//html[text()='av' and contains(@an,'av')]
		//html[contains(@an,'av') or/and text()='av']
		//htmltag[text()='AttributeValue' and @AttributeName='AttributeValue']
		

		
		//tagName[@AttributeName='AttributeValue' and/or  @AttributeName='AttributeValue']
		//htmltag[@AttributeName='AttributeValue' and text()='AttributeValue']
		

	}

}

