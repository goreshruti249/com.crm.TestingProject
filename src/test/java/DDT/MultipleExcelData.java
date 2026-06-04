package DDT;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class MultipleExcelData {
public static void main(String[] args) throws EncryptedDocumentException, IOException {
	FileInputStream fis=new FileInputStream("C:\\Users\\shrug\\OneDrive\\Documents\\Login.xlsx");
	Workbook wb=WorkbookFactory.create(fis);
	Sheet sh=wb.getSheet("Login");
	int row=sh.getPhysicalNumberOfRows();
	int column=sh.getRow(0).getPhysicalNumberOfCells();
	
	String[][] str= new String[row][column];
	
	//	String[][] str=new String[10][2];
    //	for(int i=0;i<10;i++) {
    //		for(int j=0;j<2;j++) {
	
	for(int i=0;i<row;i++) {
		for(int j=0;j<column;j++) {
			str[i][j]=sh.getRow(i).getCell(j).toString();
			System.out.println(str[i][j]);
			
		}
		System.out.println("===============");
		
	}
}
}
