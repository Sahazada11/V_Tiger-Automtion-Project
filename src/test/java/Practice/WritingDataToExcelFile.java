package Practice;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class WritingDataToExcelFile {
	public static void main(String[] args) throws Exception {
	FileInputStream fis = new FileInputStream("‪C:\\Users\\DELL\\OneDrive\\Desktop\\Practice.xlsx");
	Workbook wb = WorkbookFactory.create(fis);
	Cell c = wb.getSheet("motors").createRow(5).createCell(5);
	c.setCellValue("H2R");
	FileOutputStream fos=new FileOutputStream("‪C:\\Users\\DELL\\OneDrive\\Desktop\\Practice.xlsx");
	wb.write(fos);
	}
}
