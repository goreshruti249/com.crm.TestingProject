package Assertion;

import static org.testng.Assert.assertEquals;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class HardAssertMethods {
@Test
public void main() {
	String expected_url="https://demowebshop.tricentis.com";
	ChromeDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://demowebshop.tricentis.com/");
	String actaul_url = driver.getCurrentUrl();
	assertEquals(expected_url,actaul_url,"I am not in DWS"); // This 3rd arguments is useful for theif the condition not satified
//	System.out.println("I am in DWS home page");
	driver.close();
	
	
}
}
