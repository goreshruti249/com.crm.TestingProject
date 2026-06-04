package Functional;

import static org.testng.Assert.fail;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class Homepage {
	@Test(priority=1,groups="regression")
	   public void tc_005(){
		Reporter.log("I am tc_005" ,true);
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.asics.co.in/store-locator");
		driver.close();
		fail();
	  }
	
	
	@Test(priority=2,groups="regression")
	   public void tc_006(){
		Reporter.log("I am tc_006" ,true);
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://redtape.com/");
		driver.close();
		fail();
	  }
}
