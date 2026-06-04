package PageObjectRepository;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

import com.crm.FileUtility.ReadFromProperties;
import com.crm.POM.HomePage;


public class Sample {
	public static WebDriver driver=null;
	@Test
	public void main1() throws IOException, InterruptedException {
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
	   
	   
	   HomePage home=new HomePage(driver);
	   
	   // This are not a safe way to access the data so to safe that we are going to encapsulation.
	   // error is occure due to change the access modifier as public to private for safetly purpose
	   /*
	   home.login_link.click();
	   home.email.sendKeys(userName);
	   home.password.sendKeys(passWord);
	   home.login_button.click();
	   home.books.click();
	   */
	   
	}
	   
}
