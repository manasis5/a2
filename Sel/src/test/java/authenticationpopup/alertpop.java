package authenticationpopup;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class alertpop {
@Test
	public void assing() {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/javascript_alerts ");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1000));
//		driver.findElement(By.xpath("//button[text()='Click for JS Alert']")).click();
//		driver.switchTo().alert().accept();
		
		
	//	driver.findElement(By.xpath("//button[text()='Click for JS Confirm']")).click();
//		driver.switchTo().alert().dismiss();
	//	String m = driver.switchTo().alert().getText();
		//System.out.println(m);
		
		
		driver.findElement(By.xpath("//button[text()='Click for JS Prompt']")).click();
		  Alert al5 = driver.switchTo().alert();
		  al5.sendKeys("mmmm");
		  al5.accept();
		
	}

}
