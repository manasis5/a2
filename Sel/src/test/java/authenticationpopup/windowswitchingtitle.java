package authenticationpopup;

import java.util.Set;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class windowswitchingtitle {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://demo.automationtesting.in/Windows.html ");
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//a[text()='Open New Seperate Windows']")).click();
		driver.findElement(By.xpath("//button[text()='click']")).click();
		Set<String> allwin = driver.getWindowHandles();
		for (String b : allwin) {
			driver.switchTo().window(b);
			@Nullable
			String t = driver.getTitle();
			//System.out.println(t);
			if(t.contains("Selenium"))
			{
				break;
			}
			
		}
		
      driver.findElement(By.xpath("//a[text()='Submit your talk.']")).click();
      Set<String> allwin1 = driver.getWindowHandles();
		for (String b1 : allwin1) {
			driver.switchTo().window(b1);
			@Nullable
			String t1 = driver.getTitle();
			System.out.println(t1);
			if(t1.contains("Submit a Talk - SeleniumConf"))
			{
				break;
			}
			
		}
      driver.findElement(By.xpath("//span[text()='Dark']")).click();
      Set<String> allwin2 = driver.getWindowHandles();
		for (String b2 : allwin2) {
			driver.switchTo().window(b2);
			@Nullable
			String t2 = driver.getTitle();
			System.out.println(t2);
			if(t2.contains("Frames & windows"))
			{
				break;
			}
			
		}
		  driver.close();
	}

}
