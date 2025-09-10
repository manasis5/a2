package authenticationpopup;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.locators.RelativeLocator;

public class relativelocator {

	public static void main(String[] args) throws Throwable {
		WebDriver driver=new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/");
		driver.manage().window().maximize();
		Thread.sleep(3000);
//		driver.findElement(By.xpath("//a[text()='Log in']")).click();
//		driver.findElement(By.xpath("//input[@value=\"Log in\"]")).click();
//		String m = driver.findElement(By.xpath("//span[starts-with(text(),'Login w')]")).getText();
//		System.out.println(m);
		
		//........................................................................
		
//	     WebElement search = driver.findElement(By.xpath("//input[@class=\"search-box-text ui-autocomplete-input\"]"));
//		 driver.findElement(RelativeLocator.with(By.tagName("input")).toRightOf(search)).click();
//		
//		 WebElement search = driver.findElement(By.xpath("//input[@class=\"button-1 search-box-button\"]"));
//		 driver.findElement(RelativeLocator.with(By.tagName("input")).toLeftOf(search)).sendKeys("Books");
//		 ...................................................................................................
//		 driver.findElement(By.xpath("//a[text()='Log in']")).click();
//		 WebElement p = driver.findElement(By.id("Password"));
//		 driver.findElement(RelativeLocator.with(By.tagName("input")).above(p)).sendKeys("manasi@123");
//		 
//		 WebElement d = driver.findElement(By.id("Email"));
//		 driver.findElement(RelativeLocator.with(By.tagName("input")).below(d)).sendKeys("manasi");
//		 .......................................................................................................
//		 WebElement l = driver.findElement(By.xpath("//a[text()='Log in']"));
//		 driver.findElement(RelativeLocator.with(By.tagName("input")).near(l)).sendKeys("books");
		

	}

}
