package automate;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class xpathlocator {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.flipkart.com/");
		
		//visible text://html[text()='av']
       // driver.findElement(By.xpath("//span[text()='Minutes']")).click();
		
		//contains ://html[contains(@an,'av')]
		//driver.findElement(By.xpath("//input[contains(@placeholder,'S')]")).sendKeys("PUMA");
		
		//containsvisibletext://html[contains(text(),'av')]
		//driver.findElement(By.xpath("//span[contains(text(),'Flight Bookings')]")).click();
		driver.findElement(By.xpath("//span[contains(text(),'Electronics')]")).click();
		
		
	}

}
