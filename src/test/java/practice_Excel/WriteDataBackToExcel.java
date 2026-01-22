package practice_Excel;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class WriteDataBackToExcel {

	public static void main(String[] args) throws EncryptedDocumentException, IOException
	{
		FileInputStream fis = new FileInputStream("./Data/Excel_File/excel_expected_condition.xlsx");
		
		Workbook book = WorkbookFactory.create(fis);
		
		book.getSheet("Condition").getRow(0).createCell(4).setCellValue("Status");
		
//		book.createSheet("New_Sheet").createRow(0).createCell(0).setCellValue("Swapna");
//		System.out.println("done");
		
		FileOutputStream fos = new FileOutputStream("./Data/Excel_File/excel_expected_condition.xlsx");
		
		book.write(fos);
		
		book.close();

	}

}
