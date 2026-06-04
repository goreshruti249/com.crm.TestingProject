package com.crm.JavaUtility;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;

public class Screenshot {
public static String fileName() {
	LocalDateTime dateTime=LocalDateTime.now();
	String dynamic=dateTime.toString().replaceAll(":", "_");
	System.out.println(dynamic);
	String fileName="dwsHome"+dynamic;
	System.out.println(fileName);
	return fileName;

   }
   public static void takeScreenshot(WebDriver driver,String path, String fileName) throws IOException {
	   TakesScreenshot ts=(TakesScreenshot) driver; 
	   File from=ts.getScreenshotAs(OutputType.FILE);
		File to=new File("C:\\Users\\shrug\\Testing\\com.crm.seleniumM8\\Screenshots\\"+fileName+".png");
		FileHandler.copy(from, to);
   }
  
}
