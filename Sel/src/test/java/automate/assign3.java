package automate;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class assign3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.flipkart.com/");
		driver.findElement(By.xpath("//input[@type='text' and @autocomplete='off']")).sendKeys("iphone"); 
		driver.findElement(By.xpath("//button[@type='submit' or @class='_2iLD__']")).click();
		String a = driver.findElement(By.xpath("//div[.='Apple iPhone 15 (Black, 128 GB)']/../following-sibling::div[1]/div[1]/div[1]/div[1]")).getText();
		System.out.println(a);

	}

}
//following sibling