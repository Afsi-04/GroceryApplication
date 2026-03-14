package utilities;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import constant.Constant;

public class ExcelUtility {//to read values from excel
	
	  // Static objects so they can be used by all methods
    static FileInputStream fr;   // Reads the Excel file from the system
    static XSSFWorkbook wb;      // Represents the workbook (entire Excel file)
    static XSSFSheet sh;         // Represents the sheet inside the workbook

	
	
	  // Method to read STRING data from Excel
    public static String getStringData(int a, int b, String sheet) throws IOException
    {
        // Open the Excel file using FileInputStream
//        fr = new FileInputStream("D:\\ExcelForJava.xlsx");
    	String filepath=Constant.TESTDATAFILE;//calling the constant variable,which has the file path, from Constant class
    	fr = new FileInputStream(filepath);
        
        // Create Workbook object to access the Excel file
        wb = new XSSFWorkbook(fr);

        // Access the sheet named "sheet1"
        sh = wb.getSheet(sheet);

        // Get the required row using row index 'a'
        XSSFRow rr = sh.getRow(a);

        // Get the required cell using column index 'b'
        XSSFCell cc = rr.getCell(b);

        // Return the string value stored in the cell
        return cc.getStringCellValue();
    }


    // Method to read NUMERIC data from Excel
    public static String getnumericdata(int a, int b, String sheet) throws IOException
    {
        // Open the Excel file
        

        String filepath=Constant.TESTDATAFILE;//calling the constant variable from Constant class
        fr = new FileInputStream(filepath);
        
        // Load the workbook
        wb = new XSSFWorkbook(fr);

        // Access the sheet
        sh = wb.getSheet(sheet);

        // Get the row
        XSSFRow rr = sh.getRow(a);

        // Get the cell
        XSSFCell cc = rr.getCell(b);

        // Excel numeric values are double by default, so we cast it to int
        int value = (int) cc.getNumericCellValue();

        // Convert the integer to String and return it
        return String.valueOf(value);
    }

}
