package authenticationpopup;
import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class handliingdropdown {

	public static void main(String[] args)  {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//a[text()='Create new account']")).click();
		WebElement da = driver.findElement(By.id("day"));
//		da.click();
//		da.sendKeys(Keys.ARROW_UP);
//		da.sendKeys(Keys.ARROW_UP);
//		da.sendKeys(Keys.ARROW_UP);
	WebElement m = driver.findElement(By.id("month"));
//		m.click();
//		m.sendKeys(Keys.ARROW_DOWN);
//		m.sendKeys(Keys.ARROW_DOWN);
//		m.sendKeys(Keys.ARROW_DOWN);
//		m.sendKeys(Keys.ARROW_DOWN);
		//..................................
//		Robot robo=new Robot();
//		robo.keyPress(KeyEvent.VK_DOWN);
//		robo.keyRelease(KeyEvent.VK_DOWN);
//		robo.keyPress(KeyEvent.VK_DOWN);
//		robo.keyRelease(KeyEvent.VK_DOWN);
//		
		Select select=new Select(da);
		//select.selectByIndex(0);
		//select.selectByValue("29");
		List<WebElement> a = select.getOptions();
		for (WebElement w : a) {
			System.out.println(w.getText());
			
		}
		
		
//		select.selectByVisibleText("1");
		Select selec=new Select(m);
		List<WebElement> b= selec.getOptions();
		for (WebElement c : b) {
			System.out.println(c.getText());
			
		}
		
		//selec.selectByIndex(8);
		//selec.selectByValue("9");
		//selec.selectByVisibleText("Sep");
		
		
//		 WebElement y = driver.findElement(By.id("year"));
//	 Select select3=new Select(y);
////		 select3.selectByValue("1998");
//		 select3.selectByVisibleText("1944");
//		 
//		 
		
		
		
		
		
		

	}

}
