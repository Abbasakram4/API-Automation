package POM;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

import Base.TestBase;

public class LoginPageWebelements extends TestBase{
	
	@FindBy(xpath = "//input[contains(@placeholder,'Username')]")
	public static WebElement un;
	
	@FindBy(xpath = "//input[contains(@placeholder,'Password')]")
	public static WebElement pass;
	
	@FindBy(xpath = "//div[contains(@class,'error-message-container error')]")
	public static WebElement err;
	
	@FindBy(xpath = "//input[contains(@data-test,'login-button')]")
	public static WebElement log;
	
	public LoginPageWebelements()
	{
	PageFactory.initElements(driver, this);
	}
	
	public static void ValidCred()
	{
		un.sendKeys("standard_user");
		pass.sendKeys("secret_sauce");
	}
	public static void InValidCred()
	{
		un.sendKeys("standar");
		pass.sendKeys("secret");
	}
	public static void click()
	{
		log.click();
	}
	
	public static void checkerror()
	{
		ww.until(ExpectedConditions.visibilityOf(err));	
		System.out.println("Error msg is displayed");
	}
	

}
