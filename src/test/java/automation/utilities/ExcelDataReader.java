package automation.utilities;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Class to read data from excel file and add it to List map
 */
public class ExcelDataReader {
	
	/** Method to read excel data and add it to List of Map(row data)
	 * @param filePath
	 * @param sheetName
	 * @return List of row data
	 * @throws IOException
	 */
	public static List<Map<String, String>> readExcel(String filePath, String sheetName) throws IOException {
		List<Map<String, String>> data = new ArrayList<>();
        //Creating FileInputStream object with test data file
		FileInputStream fis = new FileInputStream(filePath);
		XSSFWorkbook workbook = new XSSFWorkbook(fis);
		XSSFSheet sheet = workbook.getSheet(sheetName);
       		
		for (int r = 1; r <= sheet.getLastRowNum(); r++) {
			Row row = sheet.getRow(r);
			//skip taking values from row if its empty
			if (isRowEmpty(row))
				continue;
			Row headerRow = sheet.getRow(0);
			Map<String, String> rowData = new LinkedHashMap<>();
			for (int c = 0; c < headerRow.getLastCellNum(); c++) {
				String key = headerRow.getCell(c).getStringCellValue();
				Cell cell = row.getCell(c, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK);
				cell.setCellType(CellType.STRING);
				rowData.put(key, cell.getStringCellValue());
			}
			//add rows data to data map

			data.add(rowData);
		}

		workbook.close();
		return data;
	}
	/** Method to verify if Row is empty or not
	 * @param row
	 * @return boolean
	 */
	private static boolean isRowEmpty(Row row) {
		if (row == null)
			return true;
		for (int c = row.getFirstCellNum(); c < row.getLastCellNum(); c++) {
			Cell cell = row.getCell(c, Row.MissingCellPolicy.RETURN_BLANK_AS_NULL);
			if (cell != null && cell.getCellType() != CellType.BLANK) {
				if (cell.getCellType() == CellType.STRING && cell.getStringCellValue().trim().isEmpty()) {
					continue;
				}
				return false;
			}
		}
		return true;
	}
}
