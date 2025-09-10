package automate;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ass2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get(" https://www.prokabaddi.com/standings ");
		String a=driver.findElement(By.xpath("//p[.='Haryana Steelers']")).getText();
		String i = driver.findElement(By.xpath("//p[.='Haryana Steelers']/../../../../div[9]/p[1]")).getText();
		String j=driver.findElement(By.xpath("//p[.='Haryana Steelers']/../../../../div[3]")).getText();
		String k=driver.findElement(By.xpath("//p[.='Haryana Steelers']/../../../../div[4]")).getText();
		String l=driver.findElement(By.xpath("//p[.='Haryana Steelers']/../../../../div[5]")).getText();
		System.out.println(a);
		System.out.println("matches played :"+j);
		System.out.println("win:"+k);
		System.out.println("Loss :"+l);
		System.out.println("Total score:"+i);

	}

}
