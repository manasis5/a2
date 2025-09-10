package automate;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class assign4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.flipkart.com/");
		driver.findElement(By.xpath("//input[@type='text' and @autocomplete='off']")).sendKeys("iphone"); 
		driver.findElement(By.xpath("//button[@type='submit' or @class='_2iLD__']")).click();
		String s = driver.findElement(By.xpath("//div[.='Apple iPhone 13 (Starlight, 128 GB)']/ancestor::div[@class='yKfJKb row']//div[@class='Nx9bqj _4b5DiR']")).getText();
        System.out.println(s);
	}

}
