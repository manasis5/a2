package automate;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class radio {

	public static void main(String[] args) throws Throwable {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");	
		driver.manage().window().maximize();
		WebElement img = driver.findElement(By.xpath("//a[text()='Create new account']"));
		if(img.isDisplayed())
		{
		 img.click();
		 
		}else
		{
			System.out.println("not displayed");
		}
//		WebElement radio=driver.findElement(By.xpath("//input[@value='1']"));
//		Thread.sleep(2000);
//		radio.click();
//		if(radio.isSelected())
//		{
//			System.out.println("selected");
//		}
		//WebElement s=driver.findElement(By.xpath("//a[text()='മലയാളം']"));
//		System.out.println(s.getLocation().getX());
//		System.out.println(s.getLocation().getY());
//		System.out.println(s.getSize().getHeight());
//		System.out.println(s.getSize().getWidth());
//		
//		
//		System.out.println(s.getRect().getX());
//		System.out.println(s.getRect().getHeight());
//		System.out.println(s.getRect().getY());
//		System.out.println(s.getRect().getWidth());
//		
  //String name1 = driver.findElement(By.name("websubmit")).getTagName();
//		System.out.println(name);
//	WebElement m = driver.findElement(By.name("websubmit"));
//		System.out.println(m.getAttribute("class"));
//		System.out.println(m.getDomAttribute("type"));
//		System.out.println(m.getDomProperty("isConnected"));
////		
//		WebElement d=driver.findElement(By.xpath("//div[text()='Create a new account']"));
//		
//				System.out.println(d.getCssValue("font-size"));
//	WebElement mn=driver.findElement(By.xpath("//input[@name='firstname']"));
//			System.out.println(mn.getCssValue("background"));
//		driver.quit();
//  System.out.println(m.getAriaRole());
//  String name = driver.findElement(By.name("websubmit")).getAccessibleName();
// System.out.println(name);
 
			
	}
	

}
