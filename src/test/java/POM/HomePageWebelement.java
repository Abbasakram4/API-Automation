package POM;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

import Base.TestBase;

public class HomePageWebelement extends TestBase{
	
	@FindBy(xpath = "//a[text()='Twitter']")
	public static WebElement tw ;
	
	
	public HomePageWebelement()
	{
		PageFactory.initElements(driver, this);
	}
	
	
	public static void checkLogin()
	{

		ww.until(ExpectedConditions.visibilityOf(tw));
		
		System.out.println("Test case passed we have succesfully logged in");
		
	}

}
