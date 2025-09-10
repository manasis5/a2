package partb;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class b5 {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://jqueryui.com/resources/demos/droppable/default.html \r\n");
		driver.manage().window().maximize();
		WebElement a = driver.findElement(By.id("draggable"));
		WebElement b = driver.findElement(By.id("droppable"));
		Actions act=new Actions(driver);
		act.clickAndHold(a).release(b).build().perform();
		//act.dragAndDrop(a, b).perform();
	}
	
}
