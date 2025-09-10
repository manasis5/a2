package authenticationpopup;

import java.time.Duration;
import java.util.Set;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class exmaple2 {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.flipkart.com");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.findElement(By.name("q")).sendKeys("iphone",Keys.ENTER);
		driver.findElement(By.xpath("//div[text()='Apple iPhone 16 (Black, 128 GB)']")).click();
		Set<String> allwin = driver.getWindowHandles();
		for (String b : allwin) {
			driver.switchTo().window(b);
			@Nullable
			String t = driver.getTitle();
			System.out.println(t);
			if(t.contains("Apple iPhone 16 (Black, 128 GB)"))
			{
				break;
			}

	}
		String a = driver.findElement(By.xpath("//div[text()='₹69,999' and @class='Nx9bqj CxhGGd']")).getText();
		System.out.println(a);

}
}
