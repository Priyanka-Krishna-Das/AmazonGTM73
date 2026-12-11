package Utility;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelFileReader {
	
		 public static Object[][] getExcelData() throws IOException {
		// Open Excel File
	    FileInputStream fis = new FileInputStream("D:\\Java-Grotech\\BasicPlayright\\target\\TestData\\AmazonSearchProduct.xlsx");

	    // Create Workbook
	    XSSFWorkbook wb = new XSSFWorkbook(fis);

	    // Get Sheet
	    XSSFSheet sh = wb.getSheet("SearchProduct");
	    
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
	 // Get total rows
        int rows = sh.getLastRowNum();

        Object[][] data = new Object[rows][1];

        DataFormatter df = new DataFormatter();

        // Fetch Data
        for (int i = 1; i <= rows; i++) {

            data[i - 1][0] = df.formatCellValue(
                sh.getRow(i).getCell(0));
        }


	    // Close Workbook
	    wb.close();
	    fis.close();
	    return data;
		 
	}
		 
//		    // Fetch Data
//		    String username = sh.getRow(1).getCell(0).getStringCellValue();
	//
//		    String password = sh.getRow(1).getCell(1).getStringCellValue();
	//
//		    // Print Data
//		    System.out.println("Username: " + username);
//		    System.out.println("Password: " + password);


}
