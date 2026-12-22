package test;

import org.apache.poi.ss.usermodel.*;

import java.io.*;
import java.util.Date;

public class Selenium_15 {

    public static void main(String[] args) throws IOException {

//        // Parameterization
//        // How to extract the data from Excelsheet
//        // Not Related to Selenium Library
//        // Test Data Stored in = Excelsheet or Json File
//
//        String path = "C:/Users/akash/Desktop/Test Data.xlsx";
//
//        // InputStream is used to get the data from Excelsheet
//        // InputStream file = new FileInputStream(path);
//        FileInputStream file = new FileInputStream(path);
//
//        // OutputStram is used to send/store the data Excelsheet
//        // FileOutputStream file_out = new FileOutputStream(path);
//
//        Workbook book = WorkbookFactory.create(file); // Open the File
//        Sheet sheet = book.getSheet("Test data"); // Select the sheet
//
//        // Task - check the result
//        int lastRowNo = sheet.getLastRowNum();  // Get the last Row number from sheet
//        Row row = sheet.getRow(4);  // Select the Row - index = 0,1,2,3..........
//
//        // Task - check the result
//        short lastCell = row.getLastCellNum() ;  // Get the last Cell number from Row
//        Cell cell = row.getCell(1); // Select the cell - index = 0,1,2,3..........
//
//        // To get the data from Cell
//        String data = cell.getStringCellValue();    // Used to get String type data
//        double value = cell.getNumericCellValue();  // Used to get numeric type data
//        Date date = cell.getDateCellValue();        // Used to get Date type data
//
//        // Using Method Chaining
//        data = WorkbookFactory.create(file).getSheet("").getRow(2).getCell(1).getStringCellValue();


        String path = "C:/Users/akash/Desktop/Test Data.xlsx";
        FileInputStream file = new FileInputStream(path);
        // String data = WorkbookFactory.create(file).getSheet("Test Data").getRow(9).getCell(1).getStringCellValue();
        // double data = WorkbookFactory.create(file).getSheet("Test Data").getRow(4).getCell(1).getNumericCellValue();
        Date data = WorkbookFactory.create(file).getSheet("Test Data").getRow(9).getCell(1).getDateCellValue();
        System.out.println(data);


        // Task - 1
        // getLastRowNumber and getLastCellNumber - Check what is result

        // Task - 2 : In 2 way
        // Entire Excellsheet data print with below format
        // Username, Password,
        // Tester_1, Auto@111,
        // Tester_2, Auto@222,
        // Tester_3	 Auto@333,
        // Tester_4, Auto@444,
        // Tester_5, Auto@555,

        // Keep - WorkbookFactory.create(file).getSheet("Test Data") outside the loop
        // Keep - WorkbookFactory.create(file).getSheet("Test Data") within the Loop  - Close file before next iteration

        // Not like this
        // Username,
        // Password,
        // Tester_1,
        // Auto@111,
        // Tester_2,
        // Auto@222,

        // Task 3 -
        // Create the user define method to get the data from excelsheet and use it in main method
        // Working - Method accept the specific Sheet name, row number and cell number
        // Return the data present in the cell
        //  It should work for all three type of data
        //      If cell has string then return string
        //      If cell has number then return double
        //      If cell has Date then return Date
        //     Use Try and Catch

        // Task 4 : Google Search not AI
        // How store / set / send the data to excelsheet

        // Task 5 : Google Search not AI
        // How to get the data from Json file


    }
}

















