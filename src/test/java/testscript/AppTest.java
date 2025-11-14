package testscript;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class AppTest{
	WebDriver driver;
	@BeforeMethod
	public void beforMethod() {
		driver=new ChromeDriver();
		driver.get("https://groceryapp.uniqassosiates.com/admin/login");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));//applyat all class element
		driver.manage().window().maximize();
		
	}
	@AfterMethod
	public void afterMethode() {}
	
	
}