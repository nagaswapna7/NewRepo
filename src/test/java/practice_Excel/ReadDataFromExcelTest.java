package practice_Excel;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReadDataFromExcelTest {

	public static void main(String[] args) throws EncryptedDocumentException, IOException 
	{
		FileInputStream fis = new FileInputStream("C:\\Users\\venka\\OneDrive\\Documents\\DWS_TestScriptData.xlsx");
		
		Workbook book = WorkbookFactory.create(fis);
		
		String data = book.getSheet("Register").getRow(1).getCell(2).getStringCellValue();
		System.out.println(data);
		
		book.close();
	}

}
