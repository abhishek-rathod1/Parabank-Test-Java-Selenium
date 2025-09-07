package utils;

import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtils {
	
	private static Workbook workbook;
	
	public static void loadExcel(String filePath) {
		try {
			FileInputStream fis = new FileInputStream(filePath);
			workbook = new XSSFWorkbook(fis);
			
		}catch(Exception e) {
			throw new RuntimeException("Could not load excel file: "+e.getMessage());
		}
	}
	
	public static String getCellValue(String sheetName, int row, int col) {
		Sheet sheet = workbook.getSheet(sheetName);
		Row r = sheet.getRow(row);
		Cell cell = r.getCell(col);
		return cell.toString();
		
	}
	
	public static int getRowCount(String sheetName) {
		Sheet sheet = workbook.getSheet(sheetName);
		return sheet.getLastRowNum();
	}

}
