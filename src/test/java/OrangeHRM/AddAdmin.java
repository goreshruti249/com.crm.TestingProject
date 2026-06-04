package OrangeHRM;

	import java.time.Duration;

	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

	public class AddAdmin {
	  @Test
	  public void main1() throws InterruptedException {
		  WebDriver driver=new ChromeDriver();
		  driver.manage().window().maximize();
		 
		  WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		  driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		  
		   driver.findElement(By.name("username")).sendKeys("Admin");
		  
		   driver.findElement(By.name("password")).sendKeys("admin123");
		   
		  driver.findElement(By.xpath("//div[@class='oxd-form-actions orangehrm-login-action']/button")).click(); 
		  
	        driver.findElement(By.xpath("//span[text()='Admin']")).click();

	        
	        driver.findElement(By.xpath("//button[normalize-space()='Add']")).click();

	        
//	        driver.findElement(By.xpath("(//div[@class='oxd-select-text-input'])[1]")).click();
//	        driver.findElement(By.xpath("//span[text()='Admin']")).click();
            
	        
			wait.until(ExpectedConditions.elementToBeClickable(
	                By.xpath("(//div[contains(@class,'oxd-select-text-input')])[1]")))
	                .click();

	        wait.until(ExpectedConditions.elementToBeClickable(
	                By.xpath("//span[text()='Admin']")))
	                .click();
	       
	        WebElement empName = driver.findElement(By.xpath("//input[@placeholder='Type for hints...']"));
	        empName.sendKeys("ShrutiGore2");

	        Thread.sleep(3000);
	        wait.until(ExpectedConditions.elementToBeClickable(
	                By.xpath("(//div[contains(@class,'oxd-select-text-input')])[2]")))
	                .click();

	        wait.until(ExpectedConditions.elementToBeClickable(
	                By.xpath("//span[text()='Enabled']")))
	                .click();
	       
//	        driver.findElement(By.xpath("//div[@role='option']")).click();
//
//	       
//	        driver.findElement(By.xpath("(//div[@class='oxd-select-text-input'])[2]")).click();
//	        driver.findElement(By.xpath("//span[text()='Enabled']")).click();

	       
	        driver.findElement(By.xpath("//label[text()='Username']/parent::div/following-sibling::div/input")).sendKeys("Shruti");

	        
	        driver.findElement(By.xpath("(//input[@type='password'])[1]")).sendKeys("Shruti@123");

	      
	        driver.findElement(By.xpath("(//input[@type='password'])[2]")).sendKeys("Shruti@123");

	        
	        driver.findElement(By.xpath("//button[@type='submit']")).click();

	        Thread.sleep(5000);

	        driver.quit();
		  
		  
		  
		  
		  
	  }
	

}
