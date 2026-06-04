package DDT;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.testng.annotations.Test;

import com.crm.Data.Path;
import com.crm.FileUtility.ReadFromExcel;

public class ReadExcel {
@Test
   public void test2() throws EncryptedDocumentException, IOException {
	
	String username1=ReadFromExcel.singleDate(Path.getDwsLogin(), "sheet1", 0, 0);
	System.out.println(username1);
	
	String password1= ReadFromExcel.singleDate(Path.getDwsLogin(),"sheet1",0,1);
	System.out.println(password1);
	
	String username2=ReadFromExcel.singleDate(Path.getDwsLogin(), "sheet1", 1, 0);
	System.out.println(username2);
	
	String password2= ReadFromExcel.singleDate(Path.getDwsLogin(),"sheet1",1,1);
	System.out.println(password2);
}
}
