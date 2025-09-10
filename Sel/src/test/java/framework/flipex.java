package framework;

import java.io.FileInputStream;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import pom_repo.flipkart;

public class flipex {

	public static void main(String[] args) throws Throwable {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		FileInputStream a = new FileInputStream("C:\\Users\\manas\\OneDrive\\Desktop\\selenium\\file1.properties");
        Properties p = new Properties();
        p.load(a);
        
        String url = p.getProperty("url");
        driver.get(url);
        
        flipkart f=new flipkart(driver);
        f.getSearchbar().sendKeys("iphone");
        f.getSearch().click();
	}
}
