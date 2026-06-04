package Assignment;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;
public class Class2 {

	@Test(priority = 0,groups = "System")
	public void tc_03() throws Exception {
		WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(1000);


		driver.findElement(By.partialLinkText("Log")).click();
		Thread.sleep(1000);

		driver.findElement(By.name("Email")).sendKeys("shrutigore26@gmail.com");
		Thread.sleep(500);

		driver.findElement(By.className("password")).sendKeys("123456");
		Thread.sleep(500);

		driver.findElement(By.id("RememberMe")).click();
		Thread.sleep(500);

		driver.findElement(By.className("login-button")).click();
		Thread.sleep(2000);

		driver.findElement(By.linkText("Digital downloads")).click();
		Thread.sleep(2000);

		List<WebElement> addCart =driver.findElements(By.xpath("//input[@value='Add to cart']"));

		for (WebElement ele : addCart) {
			ele.click();
			Thread.sleep(1000);
		}

		driver.findElement(By.linkText("Shopping cart")).click();
		Thread.sleep(2000);
		List<WebElement> prices =driver.findElements(By.xpath("//span[@class='product-unit-price']"));
		double max = 0;
		int index = 0;

		for (int i = 0; i < prices.size(); i++) {
			String price =prices.get(i).getText().replace("$", "");
			double p1 =Double.parseDouble(price);
			if (p1 > max) {
				max = p1;
				index = i;
			}
		}

		List<WebElement> remove = driver.findElements(By.name("removefromcart"));
		remove.get(index).click();
		Thread.sleep(1000);
		driver.findElement(By.name("updatecart")).click();
		Thread.sleep(2000);
		System.out.println("highest price product is removed");
		driver.findElement(By.className("ico-logout")).click();
		System.out.println("Logout");
		driver.quit();
	}


	
	
	@Test(priority = 1,groups = "System")
	public void tc_04() throws Exception{
		WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(1000);

		driver.findElement(By.partialLinkText("Log")).click();
		Thread.sleep(1000);

		driver.findElement(By.name("Email")).sendKeys("shrutigore26@gmail.com");
		Thread.sleep(500);

		driver.findElement(By.className("password")).sendKeys("123456");
		Thread.sleep(500);

		driver.findElement(By.id("RememberMe")).click();
		Thread.sleep(500);

		driver.findElement(By.className("login-button")).click();
		Thread.sleep(2000);

		driver.findElement(By.linkText("Digital downloads")).click();

		Thread.sleep(2000);


		WebElement sort =driver.findElement(By.id("products-orderby"));

		WebElement display =driver.findElement(By.id("products-pagesize"));

		WebElement view =driver.findElement(By.id("products-viewmode"));

		System.out.println(sort.isEnabled());
		System.out.println(display.isEnabled());
		System.out.println(view.isEnabled());

		for(int i = 0; i <6;i++) {
			WebElement sortBy =driver.findElement(By.id("products-orderby"));
			Select s1 = new Select(sortBy);
			List<WebElement> options =s1.getOptions();
			System.out.println(options.get(i).getText());
			s1.selectByIndex(i);
			Thread.sleep(1000);
		}

		for(int i = 0;i<3;i++) {
			WebElement displayBy =driver.findElement(By.id("products-pagesize"));
			Select s2= new Select(displayBy);
			System.out.println(s2.getOptions().get(i).getText());
			s2.selectByIndex(i);
			Thread.sleep(1000);
		}

		for(int i = 0;i<2;i++) {
			WebElement viewAs =driver.findElement(By.id("products-viewmode"));
			Select s3= new Select(viewAs);
			System.out.println(s3.getOptions().get(i).getText());
			s3.selectByIndex(i);
			Thread.sleep(1000);	        	        	
		}

		driver.findElement(By.className("ico-logout")).click();
		System.out.println("Logout");
		driver.quit();
	}


}
