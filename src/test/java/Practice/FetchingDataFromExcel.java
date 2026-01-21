package Practice;
import java.util.ArrayList;

import genericUtility.ExcelUtility;

public class FetchingDataFromExcel {
	public static void main(String[] args) throws Exception {
		ExcelUtility ef=new ExcelUtility();
//		String value=ef.getSingleCellDataFromExcel("Sheet1", 2,2);
//		System.out.println(value);
		ArrayList<String> value=ef.getMultipleCellDataFromExcel("motors", 0, 0);
		System.out.println(value);
	}
}
