package authenticationpopup;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class example {

	public static void main(String[] args) throws Throwable {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://demo.automationtesting.in/Windows.html ");
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//a[text()='Open New Seperate Windows']")).click();
		driver.findElement(By.xpath("//button[text()='click']")).click();
		
		String mainid = driver.getWindowHandle();
		System.out.println(mainid);
		
		driver.findElement(By.xpath("//button[text()='click']")).click();
		
		Set<String> idd = driver.getWindowHandles();
		System.out.println(idd);
		for (String a : idd) {
			if(!mainid.equals(a))
			{
				driver.switchTo().window(a);
			}
		}
			Thread.sleep(1000);
			driver.findElement(By.xpath("//span[text()='Documentation']")).click();
			
		
		

	}

}
