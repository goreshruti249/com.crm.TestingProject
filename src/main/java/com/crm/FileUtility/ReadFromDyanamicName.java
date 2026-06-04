package com.crm.FileUtility;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;

public class ReadFromDyanamicName {
	
public static String screenShotName(WebDriver driver,String file) throws IOException {
	LocalDateTime dateTime=LocalDateTime.now();
	String dynamic=dateTime.toString().replaceAll(":", "_");
	System.out.println(dynamic);
	String fileName=file+dynamic;
	System.out.println(fileName);
	TakesScreenshot ts=(TakesScreenshot)driver;
	File from=ts.getScreenshotAs(OutputType.FILE);
	File to=new File("C:\\Users\\shrug\\Testing\\com.crm.seleniumM8\\Screenshots\\"+fileName+".png");
	FileHandler.copy(from, to);
	return fileName;
}
}
