package automate;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class preceeding {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get(" https://www.prokabaddi.com/standings ");
		String a = driver.findElement(By.xpath("//p[.='Haryana Steelers']/../../../following-sibling::div[1]")).getText();
		String b = driver.findElement(By.xpath("//p[.='Haryana Steelers']/../../../following-sibling::div[2]")).getText();
		String c= driver.findElement(By.xpath("//p[.='Haryana Steelers']/../../../following-sibling::div[3]")).getText();
		String d = driver.findElement(By.xpath("//p[.='Haryana Steelers']/../../../following-sibling::div[7]")).getText();
		System.out.println(a);
		System.out.println(b);
		System.out.println(c);
		System.out.println(d);
	}

}
