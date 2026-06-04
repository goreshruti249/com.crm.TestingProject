package DDT;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.testng.annotations.Test;

import io.opentelemetry.exporter.logging.SystemOutLogRecordExporter;

public class ReadProperties {
@Test
public void main() throws IOException {
	Properties prop=new Properties();
	FileInputStream fis= new FileInputStream("C:\\Users\\shrug\\Testing\\com.crm.advancedM8\\src\\test\\resources\\Configuration.propertie");
	prop.load(fis);
	
	String browser=prop.getProperty("browser");
	System.out.println(browser);
	String url=prop.getProperty("url");
	System.out.println(url);
	String userName=prop.getProperty("username");
	System.out.println(userName);
	String passWord=prop.getProperty("password");
	System.out.println(passWord);
}
}
