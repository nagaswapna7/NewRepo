package practice_Excel;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReadMultipleRowData_ExpectedCondition {

	public static void main(String[] args) throws EncryptedDocumentException, IOException
	{
		String expected_tc_id="tc_030";
		boolean flag=false;
		FileInputStream fis = new FileInputStream("./Data/Excel_File/excel_expected_condition.xlsx");
		Workbook book = WorkbookFactory.create(fis);
		int row_count = book.getSheet("Condition").getLastRowNum();
		for (int i = 0; i <= row_count; i++)
		{
			String data = book.getSheet("Condition").getRow(i).getCell(0).getStringCellValue();
			
			if(data.equals(expected_tc_id))
			{
				flag=true;
				int col_count = book.getSheet("Condition").getRow(i).getLastCellNum();
				for (int j = 1; j < col_count; j++) 
				{
					String data1=book.getSheet("Condition").getRow(i).getCell(j).toString();
					System.out.println(data1);
				}
						
			}
			
		}
		if(flag==false)
		{
			System.out.println(expected_tc_id+" is not available");
			
		}
	}

}
