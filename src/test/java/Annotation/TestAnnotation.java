package Annotation;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class TestAnnotation {
  @Test
  public void main1(){
	  WebDriver driver=new ChromeDriver();
	  System.out.println("Welcome to Testing.");
  }
}
