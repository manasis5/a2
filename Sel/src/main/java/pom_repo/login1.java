package pom_repo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class login1 {
	public login1(WebDriver driver)
	{
		PageFactory.initElements(driver,this);
	}
	@FindBy(id="user-name")
	private WebElement userTextField;
	
	@FindBy(id="password")
	private WebElement passTextField;
	
	@FindBy(css = "[value='LOGIN']")
	private WebElement loginButton;

	public WebElement getUserTextField() {
		return userTextField;
	}

	public WebElement getPassTextField() {
		return passTextField;
	}

	public WebElement getLoginButton() {
		return loginButton;
	}
	
	

	
}
