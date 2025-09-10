package authenticationpopup;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;

public class wait {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.saucedemo.com/v1");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.findElement(By.name("user-name")).sendKeys("standard_user");
		driver.findElement(By.name("password")).sendKeys("secret_sauce");
		WebElement login = driver.findElement(By.id("login-button"));
		
//		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(1000));
//		wait.until(ExpectedConditions.elementToBeClickable(login));
//		login.click();
//		wait.until(ExpectedConditions.titleContains("Lab"));
//		driver.findElement(By.xpath("(//button[text()='ADD TO CART'])[1]")).click();
		
		
		FluentWait  wait1=new FluentWait (driver);
		wait1.withTimeout(Duration.ofSeconds(1000));
		wait1.pollingEvery(Duration.ofSeconds(1000));
		wait1.until(ExpectedConditions.elementToBeClickable(login));
		login.click();
		
		
		

	}

}
