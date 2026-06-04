package Parameterization;
import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
public class Admin {
	@Parameters("url")
	@Test(priority=1,groups="smoke")
	   public void tc_001(String url){
		System.out.println("I am tc_001");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get(url);
		driver.close();
	  }

    @Parameters("url1")
	@Test(priority=2,groups="smoke")
	public void tc_002(String url1){
		System.out.println("I am tc_002");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get(url1);
		driver.close();
	}
	

}
