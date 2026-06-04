package System;

import static org.testng.Assert.fail;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class Leave {
	@Test(priority=1,groups="integration")
	   public void tc_009(){
		Reporter.log("I am tc_009" ,false);
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.westside.com/");
		driver.close();
		fail();
	  }
	
	@Test(priority=2,groups="integration")
	   public void tc_0010(){
		Reporter.log("I am tc_0010" ,false);
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.maxfashion.in/in/en/");
		driver.close();
		fail();
	  }
}

