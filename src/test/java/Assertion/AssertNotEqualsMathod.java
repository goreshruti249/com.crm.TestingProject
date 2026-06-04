package Assertion;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertNotEquals;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class AssertNotEqualsMathod {
	public static WebDriver driver=null;
	@BeforeMethod
	public void pre() {
		 driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demowebshop.tricentis.com/");
		System.out.println("BeforeMethod");
	}
@Test
public void main() {
	String expected_url="https://demowebshop.tricentis.com/";
	
	String actual_url=driver.getCurrentUrl();
	assertEquals(expected_url,actual_url);
	driver.findElement(By.className("ico-login")).click();
	driver.findElement(By.id("Email")).sendKeys("shrutigore26@gmail.com"); 
	driver.findElement(By.id("Password")).sendKeys("123456"); 
	driver.findElement(By.cssSelector(".button-1.login-button")).click();
	String actual_url2=driver.getCurrentUrl();
	assertNotEquals(expected_url,actual_url2,"Defect is found because login is successfully with valid credentials");

}
@AfterMethod
public void post() {
	driver.close();
	System.out.println("AfterMethod");
}

}
