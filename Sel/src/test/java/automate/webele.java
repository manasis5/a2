package automate;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class webele {

	public static void main(String[] args) throws Throwable {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.saucedemo.com/v1");
		
		 WebElement a = driver.findElement(By.name("user-name"));
		 a.sendKeys("Manasi");
		 Thread.sleep(2000);
		 a.clear();
		 a.sendKeys("standard_user");
		 WebElement p = driver.findElement(By.name("password"));
		 p.sendKeys("Manasi");
		 Thread.sleep(2000);
		 p.clear();
		 p.sendKeys("secret_sauce");
		 WebElement b=driver.findElement(By.id("login-button"));
		 b.submit();
		 

	}

}
