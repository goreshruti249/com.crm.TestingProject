package com.crm.Data;

public class Path {
  private final String conPath="C:\\Users\\shrug\\Testing\\com.crm.advancedM8\\src\\test\\resources\\Configuration.properties";
  public String getConPath() {
	  return this.conPath;
  }
  
  private static final String dwsLogin="C:\\Users\\shrug\\OneDrive\\Documents\\DwsLogin.xlsx";
  public static String getDwsLogin() {
	  return dwsLogin;
  }
  
  private final String screenshotPath="C:\\Users\\shrug\\Testing\\com.crm.seleniumM8\\Screenshots\\";
  public String getScreenshot() {
	  return screenshotPath;
  }
  	
  private static final String multipleDataPath="C:\\Users\\shrug\\OneDrive\\Documents\\DwsLogin.xlsx";
  public static String getMultipleData() {
	  return multipleDataPath;
  }
}
