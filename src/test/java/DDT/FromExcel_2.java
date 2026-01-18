package DDT;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.testng.annotations.Test;

import FileUtility.ReadFromExcel;

public class FromExcel_2 {
@Test(enabled = false)
public void main() throws EncryptedDocumentException, IOException {
	
	String username1 = ReadFromExcel.single("Sheet1",0,0);
	String password1 = ReadFromExcel.single("Sheet1",0,1);
	String username2 = ReadFromExcel.single("Sheet1",1,0);
	String password2 = ReadFromExcel.single("Sheet1",1,1);
	System.out.println(username1);
	System.out.println(username2);
	System.out.println(password1);
	System.out.println(password2);
		
	
}
@Test(enabled = false)
public void main2() throws EncryptedDocumentException, IOException {
	
	FileInputStream fis = new FileInputStream("C:\\Java Selenium\\DemoWebShop.xlsx");
	Workbook wb = WorkbookFactory.create(fis);
	Sheet sh = wb.getSheet("Sheet1");
	
	int row=sh.getPhysicalNumberOfRows();
	int column=sh.getRow(1).getPhysicalNumberOfCells();
	String[][] str = new String[row][column];
	for (int i=0; i<row; i++) {
		for (int j=0; j<column; j++) {
			str[i][j] = sh.getRow(i).getCell(j).toString();
			
		}
	}
	System.out.println(str[0][0]);
	System.out.println(str[0][1]);
	System.out.println(str[1][0]);
	System.out.println(str[1][1]);
	
}
@Test
public void main3() throws EncryptedDocumentException, IOException {
	String[][] base = ReadFromExcel.multiple("Sheet1");
			System.out.println(base[0][1]);
}

}

