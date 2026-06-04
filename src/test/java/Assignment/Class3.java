package Assignment;
import java.io.File;
import java.time.Duration;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;
public class Class3 {

	@Test(priority = 0,groups = "integration")
	public void tc_05() throws Exception {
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

		driver.findElement(By.linkText("Twitter")).click();
		Thread.sleep(2000);

		Set<String> child1 = driver.getWindowHandles();

		for (String str : child1) {
			driver.switchTo().window(str);

		}

		WebDriverWait wait= new WebDriverWait(driver,Duration.ofSeconds(15));
		WebElement create = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[contains(text(),'Create account')]")));

		if (create.isEnabled()) {

			System.out.println("Create account enabled");
		}

		else {

			throw new Exception("Create account disabled");
		}
		Thread.sleep(2000);
		create.click();
		WebElement name = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[contains(@name,name) and contains(@type,'text')]")));name.sendKeys("shruti");

		WebElement email= wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[contains(@name,name) and contains(@autocomplete,'email')]"))); email.sendKeys("mehershruti27@gmail.com");
		WebElement singleSelect = driver.findElement(By.xpath("//select[contains(@id,'SELECTOR_1')]"));

		Select sel = new Select(singleSelect);
		sel.selectByVisibleText("January");
		Thread.sleep(2000);

		WebElement singleSelect2 = driver.findElement(By.xpath("//select[contains(@id,'SELECTOR_2')]"));

		Select sel2 = new Select(singleSelect2);
		sel2.selectByValue("1");
		Thread.sleep(2000);

		WebElement singleSelect3 = driver.findElement(By.xpath("//select[contains(@id,'SELECTOR_3')]"));

		Select sel3 = new Select(singleSelect3);
		sel3.selectByValue("2026");
		Thread.sleep(2000);

		driver.switchTo().window(dws);
		driver.findElement(By.className("ico-logout")).click();
		System.out.println("Logout");
		driver.quit();
	}
	
	
	
	
	
	@Test(priority = 1,groups = "integration")

	public void tc_06() throws Exception {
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

		driver.findElement(By.linkText("YouTube")).click();
		Thread.sleep(2000);

		Set<String> child1 = driver.getWindowHandles();

		for (String str : child1) {
			driver.switchTo().window(str);

		}

		TakesScreenshot ts=(TakesScreenshot) driver;

		File from= ts.getScreenshotAs(OutputType.FILE);
		File to = new File("C:\\Users\\HP\\eclipse-workspace\\co.crm.seleniumM8\\src\\ScreenShot1\\youtube.png");

		FileHandler.copy(from, to);
		Thread.sleep(2000);

		WebElement search = driver.findElement(By.name("search_query"));

		if (search.isDisplayed()) {
			System.out.println("searchfield is displayed");

		} else {
			throw new Exception("searchfield is not displayed");

		}

		search.sendKeys("arjit singh");

		driver.switchTo().window(dws);
		driver.findElement(By.className("ico-logout")).click();
		System.out.println("Logout");
		driver.quit();
	}


}
