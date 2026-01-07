package Base;

import java.io.File;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;

public class TestBase {
	
	public static WebDriver driver ;
	public static Actions a ;
	public static	WebDriverWait ww ;
	
	public static void browserSetup()
	{
		ChromeOptions co = new ChromeOptions();
		co.addArguments("--guest");
		driver = new ChromeDriver(co);	
		a = new Actions(driver);
		ww	= new WebDriverWait(driver, Duration.ofSeconds(10));
	
	}
	
	public static void crossBrowserSetup(String d)
	{
		if(d.equals("chrome"))
		{
			ChromeOptions co = new ChromeOptions();
			co.addArguments("--guest");
			driver = new ChromeDriver(co);	
			a = new Actions(driver);
			ww	= new WebDriverWait(driver, Duration.ofSeconds(10));
		}
		else if(d.equals("firefox"))
		{
			driver = new FirefoxDriver();
			a = new Actions(driver);
			ww	= new WebDriverWait(driver, Duration.ofSeconds(10));
		
		}
	}
	
	public static void max()
	{
		driver.manage().window().maximize();		
	}
	
	public static void geturl(String b)
	{
		driver.get(b);
	}
	
	public static void ValidCred()
	{
		WebElement un = 	driver.findElement(By.xpath("//input[contains(@placeholder,'Username')]"));
		WebElement pass = 	driver.findElement(By.xpath("//input[contains(@placeholder,'Password')]"));
		un.sendKeys("standard_user");
		pass.sendKeys("secret_sauce");
	}
	
	
	public static void InValidCred()
	{
		WebElement un = 	driver.findElement(By.xpath("//input[contains(@placeholder,'Username')]"));
		WebElement pass = 	driver.findElement(By.xpath("//input[contains(@placeholder,'Password')]"));
		un.sendKeys("standar");
		pass.sendKeys("secret");
	}
	
	public static void Cred(String a, String b)
	{
		WebElement un = 	driver.findElement(By.xpath("//input[contains(@placeholder,'Username')]"));
		WebElement pass = 	driver.findElement(By.xpath("//input[contains(@placeholder,'Password')]"));
		un.sendKeys(a);
		pass.sendKeys(b);
	}
	
	public static void click()
	{
		WebElement log = 	driver.findElement(By.xpath("//input[contains(@data-test,'login-button')]"));
		log.click();
	}
	
	public static void checkLogin()
	{
	
		WebElement tw = 		driver.findElement(By.xpath("//a[text()='Twitter']"));

		ww.until(ExpectedConditions.visibilityOf(tw));
		
		System.out.println("Test case passed we have succesfully logged in");
		
	}
	
	public static void ts(String name)
	{
		try
		{
		TakesScreenshot ts = (TakesScreenshot)driver ;
		
		File tar = new File("C:\\Users\\Dell\\eclipse-workspace\\00000000000000000000000027SepWEEKEndJavaanadSelenium\\target\\"+name+".png");
	
		File cap = ts.getScreenshotAs(OutputType.FILE);
		
		FileHandler.copy(cap,tar);
		}
		catch (Exception e) {
			System.out.println(e);
		}
		
	}
	
	public static void teardown()
	{
		driver.quit();
	}
	
	// Assert 
	
	// Hard Assert - Test case will be failed 
	// Soft Assert - Test case will be passed 
	
	public static void checkerrorhardassert()
	{
		WebElement f =		driver.findElement(By.xpath("//div[contains(@class,'error-message-container error')]"));
	
		String act = f.getText();
		
		String exp = "      Epic sadface: Username and password do not match any user in this service";
		
		Assert.assertEquals(act, exp);
	}
	
	public static void checkerrordoftassert()
	{
		SoftAssert sa = new SoftAssert();
		
		WebElement f =		driver.findElement(By.xpath("//div[contains(@class,'error-message-container error')]"));
	
		String act = f.getText();
		
		String exp = "      Epic sadface: Username and password do not match any user in this service";
		
		sa.assertEquals(act, exp);
	}
	
	
	

}
