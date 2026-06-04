package ListernersMethods;

import org.testng.Reporter;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
@Listeners(com.crm.Listeners.Sample.class)
public class BasicExecution {

@Test
public void main1() {
	Reporter.log("I am Main1",true);
}
}
