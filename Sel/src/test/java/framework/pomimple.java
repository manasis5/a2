package framework;

import java.io.FileInputStream;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import pom_repo.login1;

public class pomimple {

	public static void main(String[] args) throws Throwable {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		
		//syntax1
//		drive.get("https://www.saucedemo.com/v1");
//		drive.findElement(By.cssSelector("[data-test='username']")).sendKeys("standard_user");
//		drive.findElement(By.cssSelector("[data-test='password']")).sendKeys("secret_sauce");
//		driver.findElement(By.cssSelector("[value='LOGIN']")).click();
//		
		
		FileInputStream a = new FileInputStream("C:\\Users\\manas\\OneDrive\\Desktop\\selenium\\file.properties");
        Properties p = new Properties();
        p.load(a);
        
        String url = p.getProperty("url");
        driver.get(url);
        String user = p.getProperty("username");
        String pass = p.getProperty("password");
//        driver.findElement(By.cssSelector("[data-test='username']")).sendKeys(user);
//        driver.findElement(By.cssSelector("[data-test='password']")).sendKeys(pass);
//        driver.findElement(By.cssSelector("[value='LOGIN']")).click();
        login1 l=new login1(driver);
        l.getUserTextField().sendKeys(user);
        l.getPassTextField().sendKeys(pass);
        l.getLoginButton().click();
        
        
        
        
	}

}
