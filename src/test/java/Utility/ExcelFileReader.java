package Utility;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelFileReader {

	public static Object[][] getExcelData() throws IOException {
		// Open Excel File
		FileInputStream fis = new FileInputStream(
				"D:\\Java-Grotech\\Amazon\\target\\TestData\\AmazonSearchProductFramework.xlsx");

		// Create Workbook
		XSSFWorkbook wb = new XSSFWorkbook(fis);

		// Get Sheet
		XSSFSheet sh = wb.getSheet("SearchProduct");

		// Get total rows
		int rows = sh.getLastRowNum();
		int col = sh.getLeftCol();

//		- First [] represents rows.
//		- Second [] represents columns.
		Object[][] data = new Object[rows+1][col+1];

		DataFormatter df = new DataFormatter();

		// Fetch Data
		for (int i = 0; i <= rows; i++) {

			data[i][0] = df.formatCellValue(sh.getRow(i).getCell(0));
		}

		// Close Workbook
		wb.close();
		fis.close();
		return data;

	}

//	Part	Meaning (Explanation of line 28)
//	Object	Can store different types of objects, such as String, Integer, etc.
//	First []	Number of rows
//	Second []	Number of columns
//	rows + 1	Allocates space for all Excel rows
//	1	We need only one column
	
	
//	Part	Meaning (Explanation of line 33)
//	int i = 0	Start from the first row
//	i <= rows	Continue until the last row
//	i++	Increase i by 1 after every iteration
	
	
//	(Explanation of line 36)
//	sh.getRow(i).getCell(0)
//	Gets the first cell (Column A) from that row.
//
//	Remember, Java column indexing also starts from 0.
//	
//	data[i][0]
//	- i represents the row.
//	- 0 represents the column.
//	
//	data[0][0] = "Mobile";
//	data[1][0] = "Shoes";
//	data[2][0] = "Tea";
	
//	________________________________________________________________________________
	
	// 1. NullPointerException

//	    try {
//
//	        String value = sh.getRow(1).getCell(5).getStringCellValue();
//
//	        System.out.println(value);
//
//	    }
//	    catch (NullPointerException e) {
//
//	        System.out.println("NullPointerException: Cell is empty");
//	    }
//
//	    // 2. IllegalStateException
//
//	    try {
//
//	        String value = sh.getRow(1).getCell(1).getStringCellValue();
//
//	        System.out.println(value);
//
//	    }
//	    finally {
//			System.out.println("Testing - IllegalStateException");
//		}
//	    
	// ____________________________________________________________________________

//		    // Fetch Data
//		    String username = sh.getRow(1).getCell(0).getStringCellValue();
	//
//		    String password = sh.getRow(1).getCell(1).getStringCellValue();
	//
//		    // Print Data
//		    System.out.println("Username: " + username);
//		    System.out.println("Password: " + password);

}
