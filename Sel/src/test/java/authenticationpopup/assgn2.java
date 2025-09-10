package authenticationpopup;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;


public class assgn2 {
@Test
	public void test1() {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.bigbasket.com");
		driver.manage().window().maximize();
		driver.findElement(By.xpath("(//input[@placeholder='Search for Products...'])[2]")).sendKeys("Apple");
		
		List<WebElement> allSugg = driver.findElements(By.xpath("//span[@class='Label-sc-15v1nk5-0 QuickSearch___StyledLabel2-sc-rtz2vl-7 gJxZPQ gFDEBU']"));
		
		
		for (WebElement sugg : allSugg) {
			System.out.println(sugg.getText());
			if(sugg.getText().contains("Apple - Red Delicious, Economy")) {
				sugg.click();
				break;
			}
			String name = driver.findElement(By.xpath("//*[text()='fresho! Apple - Fuji, Regular, 4 pcs Approx .550 g - 650 g']")).getText();
			System.out.println(name);
		}
	}
}
