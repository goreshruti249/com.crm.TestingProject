package DDT;

import java.io.File;

import java.io.IOException;
import java.time.Duration;
import java.time.LocalDateTime;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

import com.crm.FileUtility.ReadFromDyanamicName;

public class DynamicName {
public static void main(String[] args) throws IOException {
	
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	driver.get("https://www.geeksforgeeks.org/software-testing/architecture-of-selenium-webdriver/");
	
	String file=ReadFromDyanamicName.screenShotName(driver, "SelArchiture");
	System.out.println("Screenshot saved..."+file);
	driver.quit();
	
}
}
