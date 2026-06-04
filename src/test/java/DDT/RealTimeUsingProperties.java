package DDT;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

import com.crm.FileUtility.ReadFromProperties;

public class RealTimeUsingProperties {
   public static WebDriver driver=null;
   
   @Test
   public void test1() throws IOException, InterruptedException {
	   
	   String browser=ReadFromProperties.singleData("browser");
	   String url=ReadFromProperties.singleData("url");
	   String userName =ReadFromProperties.singleData("username");
	   String passWord=ReadFromProperties.singleData("password");
	   
	   if(browser.equalsIgnoreCase("chrome")) {
		   driver=new ChromeDriver();
	   }
	   else if(browser.equalsIgnoreCase("firefox")) {
		   driver=new FirefoxDriver();
	   }
	   else if(browser.equalsIgnoreCase("edge")) {
		   driver=new EdgeDriver();
	   }
	   else {
		   driver=new ChromeDriver();
	   }
	   driver.manage().window().maximize();
	   driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	   driver.get(url);
	   
	   WebElement login = driver.findElement(By.className("ico-login"));
	   login.click();
	   Thread.sleep(2000);
	   
	   driver.findElement(By.id("Email")).sendKeys("shrutigore26@gmail.com");
	   Thread.sleep(1000);
	   
	   driver.findElement(By.id("Password")).sendKeys("123456");
	   Thread.sleep(1000);
	   
	   driver.findElement(By.id("RememberMe")).click();
	   Thread.sleep(1000);
	   
	   driver.findElement(By.className("login-button")).click();
	   Thread.sleep(1000);
	   
	   System.out.println("Login");
	   
	   driver.close();
	   
   }
}
