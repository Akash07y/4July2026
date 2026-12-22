package test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.IOException;
import java.util.List;

public class Selenium_18 {

    public static void main(String[] args) throws IOException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://www.w3schools.com/html/html_tables.asp");

        //How to handle the HTML table - Using Relative jump
        // Find the locator for parent element i.e table tagname and then jump to table row or cell
        // //table[@id='customers']//tr    -> jump to table row
        // //table[@id='customers']//td    -> jump to table cell
        // //table[@id='customers']//tr[2]//td  -> jump to row 2 and then its all cells
        // //table[@id='customers']//tr[2]//td[1]  -> jump to row 2 and then on cell 1

        // Customize locator
        // //table[@id='customers']//tr[2]//td
        //   "//table[@id='customers']//tr[" + i + "]//td"

        List<WebElement>  cells = driver.findElements(By.xpath("//table[@id='customers']//td"));

        for(int i=0 ; i<cells.size() ; i++)
        {
            System.out.println( cells.get(i).getText() );
        }
    }

// Task -  Print like this
// Using this type of locator - "//table[@id='customers']//tr[" + i + "]//td"
//    Alfreds Futterkiste, Maria Anders, Germany,
//    Centro comercial Moctezuma, Francisco Chang, Mexico,
//    Ernst Handel, Roland Mendel, Austria,
//
//

    // Task 2 - Get the cell data fom HTML table and validate it with the data present in excelsheet
    // HTML Cell 1 == Excelsheet Cell 1
    // Actual data == Expected Data
    // If( actual == expected )
//    {
//        System.out.println("Test Pass for Cell 1");
//    }
//    else
//    {
//        System.out.println("Test Fail for Cell 1");
//    }

    // Task 3 - Get the cell data fom HTML table and validate it with the Collection
    // HTML Cell 1 == Excelsheet Cell 1


}
