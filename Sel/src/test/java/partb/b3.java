//package partb;
//
//import java.awt.AWTException;
//import java.awt.RenderingHints.Key;
//import java.awt.Robot;
//import java.awt.event.KeyEvent;
//
//import org.openqa.selenium.By;
//import org.openqa.selenium.Keys;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.chrome.ChromeDriver;
//
//public class b3 {
//	public static void main(String[] args) throws Throwable {
//		WebDriver driver=new ChromeDriver();
//		driver.get("https://www.saucedemo.com/v1");
//		driver.manage().window().maximize();
//		//.............................................................................
//		
//		//case1
//		driver.findElement(By.name("user-name")).sendKeys("standard_user");
//	 WebElement p = driver.findElement(By.name("password"));
//		p.sendKeys("secret_sauce");
//		p.sendKeys(Keys.ENTER);
		
		//case2
//		driver.findElement(By.name("user-name")).sendKeys("standard_user");
//     	driver.findElement(By.name("password")).sendKeys("secret_sauce",Keys.ENTER);
     	//..................................................................................
		//WebElement a = driver.findElement(By.name("user-name"));
	//	a.sendKeys("standard_user",Keys.TAB,"secret_sauce",Keys.ENTER);
		
		//case 4:
		//driver.findElement(By.name("user-name")).sendKeys("user-name",,Keys.TAB,"secret_sauce",Keys.ENTER)
				
		
		//-----------------------------------------------------------------------------------
		
		
//              WebElement a = driver.findElement(By.name("user-name"));
//    		  a .sendKeys("user-name",Keys.CONTROL+"a");
//              a.sendKeys(Keys.CONTROL+"c");
//              a.sendKeys(Keys.TAB,Keys.CONTROL+"v",Keys.ENTER);
//        
     	
		//.................................................................................
		
//		        driver.findElement(By.name("user-name")).sendKeys("standars-user");
//		
//
//				Robot robot=new Robot();
//				robot.keyPress(KeyEvent.VK_CONTROL);
//				robot.keyPress(KeyEvent.VK_A);
//				robot.keyRelease(KeyEvent.VK_CONTROL);
//				robot.keyRelease(KeyEvent.VK_CONTROL);
//				robot.keyRelease(KeyEvent.VK_A);
//				
//				robot.keyPress(KeyEvent.VK_CONTROL);
//				robot.keyPress(KeyEvent.VK_C);
//				robot.keyRelease(KeyEvent.VK_CONTROL);
//				robot.keyRelease(KeyEvent.VK_C);
//				
//				robot.keyPress(KeyEvent.VK_TAB);
//				robot.keyRelease(KeyEvent.VK_TAB);
//				
//				robot.keyPress(KeyEvent.VK_CONTROL);
//				robot.keyPress(KeyEvent.VK_V);
//				robot.keyRelease(KeyEvent.VK_CONTROL);
//				robot.keyRelease(KeyEvent.VK_V);
//	

		
     	
//	}
//	
//	
//
//}
