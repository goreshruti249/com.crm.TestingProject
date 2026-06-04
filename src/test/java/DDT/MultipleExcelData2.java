package DDT;

import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import com.crm.Data.Path;
import com.crm.FileUtility.ReadFromExcel;

public class MultipleExcelData2 {
public static void main(String[] args) throws EncryptedDocumentException, IOException {
	String str[][]=ReadFromExcel.multipleData(Path.getMultipleData(),"DwsLogin");
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	driver.get("https://demowebshop.tricentis.com/");
	driver.findElement(By.className("ico-login")).click();
	driver.findElement(By.id("Email")).sendKeys(str[1][0]); 
	driver.findElement(By.id("Password")).sendKeys(str[1][1]); 
}
}
