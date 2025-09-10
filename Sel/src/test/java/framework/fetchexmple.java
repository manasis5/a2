package framework;

import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class fetchexmple {
	public static void main(String[] args) throws Throwable  {
		// TODO Auto-generated method stub
		//path connection
		FileInputStream a = new FileInputStream("C:\\Users\\manas\\OneDrive\\Desktop\\selenium\\Book1.xlsx");
		//keep workbook in read mode
		Workbook book = WorkbookFactory.create(a);
		///step 3:Navigate to sheet
		Sheet sheeet = book.getSheet("Sheet1");
			
		//step 4:Navigate to row
		Row row = sheeet.getRow(0);
		
		//step5:navigate to cell
		Cell cell = row.getCell(0);
//		 String exceldata = cell.getStringCellValue();
//		System.out.println(exceldata);
		
		//formatcellvalue
		DataFormatter data = new DataFormatter();
		String exceldata1=data.formatCellValue(cell);
		System.out.println(exceldata1);
		
		
		
		
		

	}

}
