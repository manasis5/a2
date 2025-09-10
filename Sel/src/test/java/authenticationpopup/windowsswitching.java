package authenticationpopup;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class windowsswitching {

	public static void main(String[] args) throws Throwable {
		// using window id------------->handles only 2 windows
		//using window titles------------>handles multiple windows
		
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.flipkart.com");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.findElement(By.name("q")).sendKeys("iphone",Keys.ENTER);
		
		String mainid = driver.getWindowHandle();
		System.out.println(mainid);
;
		
		driver.findElement(By.xpath("//div[text()='Apple iPhone 16 (Black, 128 GB)']")).click();
		
		Set<String> allwin = driver.getWindowHandles();
		System.out.println(allwin);
		
		for (String a : allwin) {
			if(!mainid.equals(a)) {
				driver.switchTo().window(a);
			}
			
		}
		Thread.sleep(1000);
		String name=driver.findElement(By.xpath("//span[text()='Apple iPhone 16 (Black, 128 GB)']")).getText();
		System.out.println(name);
		

	}

}
