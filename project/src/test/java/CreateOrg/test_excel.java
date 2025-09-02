package CreateOrg;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class test_excel {
public static void main(String[] args) throws EncryptedDocumentException, IOException {
	FileInputStream fis = new FileInputStream("C:\\Users\\Mukes\\OneDrive\\Desktop\\selenium_new\\project\\src\\test\\resources\\get_data.xlsx");
	
	Workbook wb = WorkbookFactory.create(fis);
	
 Sheet sh = wb.getSheet("Testdata");
 
 Row ro = sh.getRow(5);
 
 Cell cl = ro.getCell(0);
 
 System.out.println(cl);
 
 
 
 
 
}
}
