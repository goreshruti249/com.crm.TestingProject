package System;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class Pim {
	@Test(priority=1,groups="functional")
	   public void tc_007(){
		Reporter.log("I am tc_007" ,true);
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.dell.com/en-in/lp");
		driver.close();
	  }
	
	
	@Test(priority=2,groups="functional")
	   public void tc_008(){
		Reporter.log("I am tc_008" ,true);
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.asus.com/in/");
		driver.close();
	  }
}
