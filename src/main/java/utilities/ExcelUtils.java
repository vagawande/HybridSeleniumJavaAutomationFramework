package utilities;

import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtils {

	// Step 1 - define path for file
	private static final String FILE_PATH = System.getProperty("user.dir") + "/src/mai/resources/LoginData.xlsx";

	// Step 2 - Create a reusable method
	public static String getTestData(String sheetName, int rowNumber, int columnNumber) {
		//EXCEL -> Workbook -> sheets -> rows and colums
		try {
            // Load/open the file, allows java to read
            FileInputStream fis = new FileInputStream(FILE_PATH);
            //contains entire Excel file,contains all sheets inside it
            Workbook workbook = WorkbookFactory.create(fis);
            //this will go to the sheet inside excel
            Sheet sheet = workbook.getSheet(sheetName);
            // Read values from the row and columns inside excel
            Row row = sheet.getRow(rowNumber);
            Cell cell = row.getCell(columnNumber);
            // Return data as String, so we can use it in our test
            return cell.getStringCellValue();
        }
        catch (Exception e) { //file is missing,sheet/row/column name is wrong
            e.printStackTrace();
            return null;
        }
		}
}
