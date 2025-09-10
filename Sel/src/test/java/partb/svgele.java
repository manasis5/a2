package partb;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class svgele {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.kayak.com/");
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//*[name()='svg' and @class='oLv- oLv--mod-saved']")).click();
		

	}

}
