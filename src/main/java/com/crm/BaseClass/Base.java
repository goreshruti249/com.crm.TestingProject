package com.crm.BaseClass;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

public class Base {
public static  WebDriver driver = null;
public static ChromeOptions options;
@BeforeClass
public  void preCondition() {
	ChromeOptions options=new ChromeOptions();
	options.addArguments("--incognito");
	String browser = "chrome";
	if(browser.equals("chrome")) {
		 driver = new ChromeDriver();
	}
	else if(browser.equals("firefox")) {
		driver = new FirefoxDriver();
	}
	else if(browser.equals("edge")) {
		 driver = new EdgeDriver();
	}
	else {
		driver = new ChromeDriver();
	}
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	driver.get("https://demowebshop.tricentis.com/");
	System.out.println("precondition");
}
@BeforeMethod
public  void login() throws InterruptedException {
	WebElement login=driver.findElement(By.className("ico-login"));
	login.click();
	Thread.sleep(1000);
	driver.findElement(By.id("Email")).sendKeys("shrutigore26@gmail.com");
	Thread.sleep(1000);
	driver.findElement(By.id("Password")).sendKeys("123456");
	Thread.sleep(1000);
	driver.findElement(By.id("RememberMe")).click();
	Thread.sleep(1000);
	driver.findElement(By.className("login-button")).click();
	Thread.sleep(1000);
	System.out.println("Login");
}
@AfterMethod
	public void logOut() throws InterruptedException {
	    try {
	        WebElement cancel = driver.findElement(
	                By.className("close"));
	        cancel.click();
	    } catch (Exception e) {
	    }
	    Thread.sleep(2000);
	    driver.findElement(By.className("ico-logout")).click();
	    System.out.println("Logout");
	
}
@AfterClass
public void postCondition() {
	driver.quit();
	System.out.println("Post condition");
}
}