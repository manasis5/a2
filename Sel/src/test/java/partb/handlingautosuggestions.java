package partb;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class handlingautosuggestions {

	public static void main(String[] args) throws Throwable {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.flipkart.com/");
		driver.manage().window().maximize();
		driver.findElement(By.name("q")).sendKeys("PUMA");
		Thread.sleep(1000);
		
		List<WebElement> a = driver.findElements(By.xpath("//ul[@class='_1sFryS _2x2Mmc _3ofZy1']//li"));
		for (WebElement p : a) {
			System.out.println(p.getText());
			if(p.getText().contains("puma slippers men"))
			{
				p.click();
				break;
			}
			
		}

	}

}
