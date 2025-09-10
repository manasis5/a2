package partb;

import java.awt.Desktop.Action;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class mouseaction {
	public static void main(String[] args)  {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.saucedemo.com/v1");
		driver.manage().window().maximize();
		WebElement a = driver.findElement(By.name("user-name"));
		WebElement b = driver.findElement(By.name("password"));
		WebElement login = driver.findElement(By.id("login-button"));
		
		Actions act=new Actions(driver);
//		act.sendKeys(a,"standard_user").perform();
//		act.sendKeys(b,"secret_sauce").perform();
//		act.click(login).perform();
		
		act.sendKeys(a,"standard_user").sendKeys(b,"secret_sauce").click(login).build().perform();
	}

}
