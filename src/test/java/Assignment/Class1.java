package Assignment;
import java.time.Duration;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;
public class Class1 {
	@Test(priority = 0,groups = "smoke")
	public void tc_01() throws Exception {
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
		Actions act= new Actions(driver);
		WebDriverWait wait =new WebDriverWait(driver, Duration.ofSeconds(15));
		WebElement giftcard= wait.until(ExpectedConditions.visibilityOfElementLocated(By.partialLinkText("Virtual Gift Card")));

		act.scrollToElement(giftcard);
		giftcard.click();
		Thread.sleep(2000);


		driver.findElement(By.id("giftcard_2_RecipientName")).sendKeys("Ram");
		Thread.sleep(1000);


		driver.findElement(By.id("giftcard_2_RecipientEmail")).sendKeys("Ram@gmail.com");
		Thread.sleep(1000);
		driver.findElement(By.id("giftcard_2_Message")).sendKeys("hello");
		Thread.sleep(1000);

		driver.findElement(By.id("addtocart_2_EnteredQuantity")).clear();
		Thread.sleep(1000);

		driver.findElement(By.id("addtocart_2_EnteredQuantity")).sendKeys("2");
		Thread.sleep(2000);

		driver.findElement(By.id("add-to-cart-button-2")).click();
		Thread.sleep(2000);

		driver.findElement(By.linkText("Shopping cart")).click();

		WebElement verifygift = driver.findElement(By.linkText("$25 Virtual Gift Card"));

		if (verifygift.isDisplayed()) {
			System.out.println("giftcard is present");

		} else {
			driver.close();
			throw new Exception("giftcard is not present");


		}
		driver.findElement(By.className("ico-logout")).click();
		System.out.println("Logout");
		driver.quit();

	}

	
	
	
	
	@Test(priority = 1,groups = "smoke")
	public void tc_02() throws Exception {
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
		String dws = driver.getWindowHandle();
		Actions act= new Actions(driver);
		WebElement facebook = driver.findElement(By.linkText("Facebook"));
		act.scrollToElement(facebook).perform();
		List<WebElement> footer;

		String mainWindow = driver.getWindowHandle();

		for (int i = 0; i < 2; i++) {

			footer = driver.findElements(By.xpath("//div[@class='column follow-us']/ul/li/a"));

			footer.get(i).click();
			Thread.sleep(3000);
			driver.switchTo().window(mainWindow);

			driver.switchTo().window(mainWindow);
			Thread.sleep(3000);
		}


		footer = driver.findElements(By.xpath("//div[@class='column follow-us']/ul/li/a"));
		footer.get(2).click();
		Thread.sleep(2000);
		driver.navigate().back();

		for (int i = 3; i < 5; i++) {

			footer = driver.findElements(By.xpath("//div[@class='column follow-us']/ul/li/a"));

			footer.get(i).click();
			Thread.sleep(3000);


			driver.switchTo().window(mainWindow);
			Thread.sleep(3000);
		}

		driver.findElement(By.linkText("Facebook")).click();
		Thread.sleep(2000);

		Set<String> child1 = driver.getWindowHandles();

		for (String str : child1) {
			driver.switchTo().window(str);

		}

		driver.findElement(By.xpath("//span[contains(text(),'Create new account')]")).click();
		Thread.sleep(2000);
		Set<String> child2 = driver.getWindowHandles();

		for (String str : child2) {
			driver.switchTo().window(str);
		}
		WebElement firstName = driver.findElement(By.xpath("//input[contains(@dir,'ltr') and contains(@id,'R_1cl2p4jikacppb6amH1')]"));
		firstName.click();
		firstName.sendKeys("shruti");


		if (firstName.getAttribute("value").equals("shruti")) {
			System.out.println("Firstname entered");


		} else {
			driver.close();
			throw new Exception("Firstname not entered");
		}
		driver.switchTo().window(dws);
		driver.findElement(By.className("ico-logout")).click();
		System.out.println("Logout");
		driver.quit();
	}



}
