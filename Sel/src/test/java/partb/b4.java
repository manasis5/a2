package partb;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class b4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.flipkart.com/");
		driver.manage().window().maximize();
	//WebElement a = driver.findElement(By.xpath("//span[text()='Minutes']"));
		Actions act=new Actions(driver);
		//act.moveToElement(a).perform();
//		WebElement b = driver.findElement(By.xpath("//span[text()='Minutes']"));
//		act.contextClick(b).perform();
//		

	}

}
