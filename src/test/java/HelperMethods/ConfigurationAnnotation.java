package HelperMethods;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class ConfigurationAnnotation {
@BeforeSuite
public void beforeSuite() {
	System.out.println("BeforeSuits");
}

@AfterClass
public void afterClass() {
	System.out.println("AfterMethod");
}

@AfterTest
public void afterTest() {
	System.out.println("AfterTest");
}

@AfterSuite
public void afterSuite() {
	System.out.println("AfterSuite");
}
@BeforeTest
public void beforeTest() {
	System.out.println("BeforeTest");
}

@BeforeClass
public void beforeClass() {
	System.out.println("BeforeClass");
}

@BeforeMethod
public void beforeMethod() {
	System.out.println("BeforeMethod");
}

@Test
public void Main1() {
	System.out.println("Main1");
}
@Test
public void Main2() {
	System.out.println("Main2");
}
@Test
public void Main3() {
	System.out.println("Main3");
}

@AfterMethod
public void afterMethod() {
	System.out.println("AfterMethod");
}


}

//Sequence is same  if they are not in a proper order : BS-BT-BC-BM-main-AM-AC-AT-AS
//if more than 1 @Test method then the flow is BS-BT-BC-BM-main1-AM-BM-main2-AM-AC-AT-AS