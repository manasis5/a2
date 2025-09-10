package framework;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class insertdatatopropertyfile {

	public static void main(String[] args) throws Throwable {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		FileInputStream a = new FileInputStream("C:\\Users\\manas\\OneDrive\\Desktop\\selenium\\file1.properties");
        Properties p = new Properties();
        p.setProperty("url", "https://www.flipkart.com");
       
        FileOutputStream f = new FileOutputStream("C:\\Users\\manas\\OneDrive\\Desktop\\selenium\\file1.properties");
        p.store(f, "");
        
	}

}
