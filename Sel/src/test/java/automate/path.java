package automate;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class path {

	public static void main(String[] args) {
		WebDriver drive=new ChromeDriver();
		drive.get("https://www.amazon.in");
		drive.findElement(By.xpath("html/body/div[1]/header[1]/div[1]/div[1]/div[2]/div[1]/form[1]/div[2]/div[1]/input[1]")).sendKeys("BUTTERFLY");

	}

}
