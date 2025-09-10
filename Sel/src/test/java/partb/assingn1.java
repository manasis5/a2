package partb;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class assingn1 {
	public static void main(String[] args) throws Throwable {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();
	driver.findElement(By.id("twotabsearchtextbox")).sendKeys("PUMA");
	Thread.sleep(1000);
	List<WebElement> a = driver.findElements(By.xpath("//div[@class='two-pane-results-container']//span"));
	
	for (WebElement b: a) {
		System.out.println(b.getText());
		Thread.sleep(1000);
		{
			if(b.getText().contains("shoes for man"))
			{
				b.click();
				break;
			}
		
	}}
	}
}
