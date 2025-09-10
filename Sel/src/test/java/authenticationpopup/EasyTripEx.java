package authenticationpopup;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class EasyTripEx {

	public static void main(String[] args) {
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.easemytrip.com/");
		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("//input[@placeholder='Departure']")).click();
		
//		driver.findElement(By.xpath("//div[text()='Sep 2025']/ancestor::div[@class='box1']//li[text()='7']")).click();

		//Dynamic Xpath
		String monthName = "Sep 2025";
		String date = "16";
		driver.findElement(By.xpath("//div[text()='"+monthName+"']/ancestor::div[@class='box1']//li[text()='"+date+"']")).click();
	}

}
