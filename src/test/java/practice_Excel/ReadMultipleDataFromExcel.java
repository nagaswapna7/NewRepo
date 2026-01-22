package practice_Excel;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReadMultipleDataFromExcel {

	public static void main(String[] args) throws EncryptedDocumentException, IOException
	{
		FileInputStream fis = new FileInputStream("./Data/Excel_File/DWS_TestScriptData.xlsx");
		
		Workbook book = WorkbookFactory.create(fis);
		
		int col_count = book.getSheet("Sheet1").getRow(0).getLastCellNum();
		
		System.out.println(col_count);
		
		int row_count = book.getSheet("Sheet1").getLastRowNum();
		
		System.out.println(row_count);
		
		for (int i = 0; i < row_count; i++) 
		{
			for (int j = 0; j < col_count; j++)
			{
				String data = book.getSheet("Sheet1").getRow(i).getCell(j).getStringCellValue();
				System.out.println(data);
			}
			System.out.println();
		}
		
		book.close();
	}

}
