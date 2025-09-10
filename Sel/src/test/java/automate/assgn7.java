package automate;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class assgn7 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.flipkart.com/");
//		WebElement a = driver.findElement(By.name("q"));
//		a.sendKeys("puma");
//		a.submit();
		WebElement img = driver.findElement(By.xpath("//input[@type='text']"));
		WebElement search=driver.findElement(By.cssSelector("[type='submit']"));
		
		if(img.isDisplayed())
		{
		 img.sendKeys("puma");
		 
		}else
		{
			System.out.println("not displayed");
		}
		if(img.isEnabled())
		{
			search.click();
		}
		else
		{
			System.out.println("not enabled");
		}
		

	}

}
