package genericUtility;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Properties;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
/**
 * this is an utility class with deals with excel files
 * @author Shaikh_Sahazada
 * @version29-10-2025
 */

public class ExcelUtility {
	
	/**
	 * this is utility/generic method using fetch the excel sheet data
	 * @param sheetName
	 * @param rowIndex
	 * @param cellIndex
	 * @return
	 * @throws Exception
	 */
	
	public String getSingleCellDataFromExcel(String sheetName,int rowIndex,int cellIndex) throws Exception {
		FileInputStream fs=new FileInputStream("C:\\Users\\DELL\\OneDrive\\Desktop\\VTiger_TestData.xlsx");
		Workbook w=WorkbookFactory.create(fs);
		Cell c=w.getSheet(sheetName).getRow(rowIndex).getCell(cellIndex);
		DataFormatter df=new DataFormatter();
		String value=df.formatCellValue(c);
		return value;
		
	}
	
	public ArrayList<String> getMultipleCellDataFromExcel(String sheetName,int firstRowIndex,int firstCellIndex) throws Exception {
		FileInputStream fs=new FileInputStream("‪C:\\Users\\DELL\\OneDrive\\Desktop\\VTiger_TestData.xlsx");
		Workbook w=WorkbookFactory.create(fs);
		Sheet sh=w.getSheet(sheetName);
		int lastRowIndex=sh.getLastRowNum();
		DataFormatter df=new DataFormatter();
		ArrayList<String> a1 = new ArrayList<String>();
		for(int i=firstRowIndex;i<=lastRowIndex;i++) {
			Row r=sh.getRow(i);
			int lastCellIndex=r.getLastCellNum();
			for(int j=firstCellIndex;j<lastCellIndex;j++) {
				Cell c=r.getCell(j);
				String value=df.formatCellValue(c);
				a1.add(value);
			}
		}
		return a1;
	}
	
	
//	public String getDataFromProperties(String key) throws Exception {
//		FileInputStream fis=new FileInputStream(IpathUtility.propertiesPath);
//		Properties prop =new Properties();
//		prop .load(fis);
//		String value=prop.getProperty(key);
//		return value;
//	}
}
