package pom_repo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.FindBys;
import org.openqa.selenium.support.PageFactory;

public class flipkart {
	
	public flipkart(WebDriver driver)
	{
		PageFactory.initElements(driver,this);
	}
	
	@FindBys({@FindBy(name = "q"),@FindBy(xpath = "//input[@title='Search for Products, Brands and More']")})
	private WebElement searchbar;
	
	@FindAll({@FindBy(xpath ="//button[@title='Search for Products, Brands and More']"),@FindBy(xpath = "//button[@type=\"submit\"]")})
	private WebElement search;

	public WebElement getSearchbar() {
		return searchbar;
	}

	public WebElement getSearch() {
		return search;
	}
	
	

}
