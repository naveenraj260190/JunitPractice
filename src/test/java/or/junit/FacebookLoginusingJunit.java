package or.junit;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.apache.commons.io.FileUtils;
import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FacebookLoginusingJunit {
	
	static WebDriver driver;
	TakesScreenshot screenshot;
	String filepath = "C:\\Users\\ashna\\eclipse-workspace\\JunitSession\\ScreenShots";
	
	@org.junit.BeforeClass
	public static void BeforeClass() {
		
		driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.manage().window().maximize();
	}
	
	@Before
	public void Beforemethod() throws IOException {
	
		screenshot = (TakesScreenshot) driver;
		File source = screenshot.getScreenshotAs(OutputType.FILE);
		File Dest = new File(filepath+"beforename.png");
		FileUtils.copyFile(source,Dest );
		
	}
		@Test
		public void tests() {
			
			driver.get("https://www.facebook.com/");
			WebElement WelcomeMsg = driver.findElement(By.xpath("//span[text()='Log in to Facebook']"));
			String ActualWlcomeMsg = WelcomeMsg.getText();
			boolean contains = ActualWlcomeMsg.contains("naveenraj");
			Assert.assertTrue("Verify after login", contains);
			
			WebElement TxtEmail = driver.findElement(By.xpath("//input[@name='email']"));
			TxtEmail.sendKeys("Naveenraj");

			String pass = TxtEmail.getDomProperty("value");
			Assert.assertEquals("Verify username ", "Naveenraj", pass);
			
			WebElement TxtPwd = driver.findElement(By.xpath("//input[@name='pass']"));
			TxtPwd.sendKeys("password");
			Assert.assertEquals("Verify username ", "Naveenraj", pass);
		
			WebElement BtnLogin = driver.findElement(By.xpath("//span[text()='Log in']"));
			BtnLogin.click();
			
		}
		
		
		@After
		public void AfterMethod() throws IOException {
			screenshot = (TakesScreenshot) driver;
			File source = screenshot.getScreenshotAs(OutputType.FILE);
			FileUtils.copyFile(source, new File(filepath+"\\after01.png"));

		}
	
	@org.junit.AfterClass
	public static void AfterClass() {
		driver.quit();
	}





}
