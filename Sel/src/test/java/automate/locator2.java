package automate;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class locator2 {


	public static void main(String[] args) throws Throwable {
		// TODO Auto-generated method stub
		WebDriver drive=new ChromeDriver();
		drive.get("https://www.amazon.in");
		@Nullable
		String title = drive.getTitle();
		System.out.println(title);
		@Nullable
		String ur = drive.getCurrentUrl();
		System.out.println(ur);
		
		
		drive.manage().window().maximize();
		Thread.sleep(1000);		
		//drive.findElement(By.linkText("MX Player")).click();
		drive.findElement(By.partialLinkText("Today's")).click();

	}

}
