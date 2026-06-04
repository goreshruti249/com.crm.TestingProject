package Functional;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class Login {
	@Test(priority=1,groups="system")
	   public void tc_003(){
		Reporter.log("I am tc_003" ,true);
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.swiggy.com/");
		driver.close();
	  }
	
	
	@Test(priority=2,groups="system")
	   public void tc_004(){
		Reporter.log("I am tc_004" ,true);
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.zomato.com/");
		driver.close();
	  }
}
