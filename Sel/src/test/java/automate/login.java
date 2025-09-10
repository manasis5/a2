package automate;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class login {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.saucedemo.com/v1");
		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("html/body/div[2]/div[1]/div[1]/div[1]/form[1]/input[1]")).sendKeys("performance_glitch_user");

	}

}
