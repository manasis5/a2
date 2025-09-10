package framework;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class inserttoexcel {

	public static void main(String[] args) throws Throwable {
		// TODO Auto-generated method stub
		
		FileInputStream a = new FileInputStream("C:\\Users\\manas\\OneDrive\\Desktop\\selenium\\Book1.xlsx");
		//keep workbook in read mode
		Workbook book = WorkbookFactory.create(a);
		///step 3:Navigate to sheet
		Sheet sheeet = book.getSheet("Sheet1");
		//step 4:Navigate to row
		Row row = sheeet.createRow(0);
		
		//step5:navigate to cell
		Cell cell = row.createCell(1);
		cell.setCellValue("hai");
		
		FileOutputStream b = new FileOutputStream("C:\\\\Users\\\\manas\\\\OneDrive\\\\Desktop\\\\selenium\\\\Book1.xlsx");
		book.write(b);
		book.close();
	}

}
