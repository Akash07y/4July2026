package test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Set;

public class Selenium_13 {

    public static void main(String[] args) throws InterruptedException, IOException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://www.w3schools.com/js/js_popup.asp");
        Thread.sleep(5000);

        WebElement alert = driver.findElement(By.xpath("(//a[text()='Try it Yourself »'])[1]"));
        alert.click();

        Set<String> address = driver.getWindowHandles();

        // Approach 1 : Switch to Child browser popup using Set Collection
        for (String addr : address) {
            if (   !(  addr.equals(driver.getWindowHandle() )  )  ) {
                // After this, All actions called through driver. will be performed on Child Browser
                driver.switchTo().window(addr);  // driver reference is switched to child browser
            }
        }

        // Element on Child Browser
        WebElement GetYourWebsite = driver.findElement(By.cssSelector("a#getwebsitebtn"));
        alert.click();






//
//        // Element on Child Browser
//        WebElement GetYourWebsite = driver.findElement(By.xpath("a#getwebsitebtn"));
//        alert.click();
















//        WebElement confim = driver.findElement(By.xpath("(//a[text()='Try it Yourself »'])[2]"));
//        WebElement prompt = driver.findElement(By.xpath("(//a[text()='Try it Yourself »'])[3]"));
//        WebElement line = driver.findElement(By.xpath("(//a[text()='Try it Yourself »'])[4]"));
//
//        // main browser   0   0   0
//        alert.click();  // 2  2   4
//        confim.click(); // 3  3   3
//        prompt.click(); // 4  1   1
//        line.click();   // 1  4   2


        // If Multiple child browser are present
        // OR Child of Child Browser is present then we can use this code also fo Set Collection

//        Set<String> address = driver.getWindowHandles();
//
//        for (String addr : address) {
//            System.out.println(addr);
//        }
//        System.out.println("---------------");
//        for (String addr : address) {
//            if (!(addr.equals(driver.getWindowHandle()))) {
//                driver.switchTo().window(addr);  // driver referance is swited to child browser
//                String url = driver.getCurrentUrl();
//                // Check, Is this the expected Child Browser, based on URL comparison
//                boolean r = url.equals("https://www.w3schools.com/js/tryit.asp?filename=tryjs_confirm");
//                if (r == true) {
//                    // Break the loop if switched to expected Child browser
//                    break;
//                }
//            }
//        }





//      //   ArrayList<String> address = driver.getWindowHandles();   -- Wrong
//
//        System.out.println("--------- Main browser Address -----------");
//        System.out.println(driver.getWindowHandle()); // MAIN page address
//
//        System.out.println("--------- Main browser and Child Browser Address Open by selenium ---------");
//        ArrayList<String> address = new ArrayList<String>( driver.getWindowHandles() ) ; // 5 string
//
//        for(int i=0 ; i< address.size() ; i++)
//        {
//            System.out.println(address.get(i));
//        }
//
//        System.out.println("--------- URL's based on index ---------");
//        driver.switchTo().window(address.get(0));
//        System.out.println( driver.getCurrentUrl() );
//        Thread.sleep(5000);
//
//        driver.switchTo().window(address.get(1));
//        System.out.println( driver.getCurrentUrl() );
//        Thread.sleep(5000);
//
//        driver.switchTo().window(address.get(2));
//        System.out.println( driver.getCurrentUrl() );
//        Thread.sleep(5000);
//
//        driver.switchTo().window(address.get(3));
//        System.out.println( driver.getCurrentUrl() );
//        Thread.sleep(5000);
//
//        driver.switchTo().window(address.get(4));
//        System.out.println( driver.getCurrentUrl() );
//        Thread.sleep(5000);
//









//        // if only one child browser is present
//


//    // How to handle the Child browser popup
//    // 1. Using getWindowHandles() get the address of child browser popups.
//
//        // To get address of MAIN browser
//        String mainPage = driver.getWindowHandle();   // Return type - String
//
//        // To get the addresses of MAIN browser and All Child Browser popup open by selenium
//        Set<String> browserAddr = driver.getWindowHandles();  // Return type - Set of String
//
//    // 2. Switch the selenium focus to child browser popup using below code
//        driver.switchTo().window("Address of Child Browser popup windo/tab");
//
//    // 3. Inspect the element on child browser and perform the actions.
//
//        // Approach 1 : Switch to Child browser popup using Set Collection
//        for (String addr : browserAddr) {
//            if (   !(  addr.equals(driver.getWindowHandle() )  )  ) {
//                // After this, All actions called through driver. will be performed on Child Browser
//                driver.switchTo().window(addr);  // driver reference is switched to child browser
//            }
//        }
//
//        // Switch back to main page again
//        // After this, All actions called through driver. will be performed on MAIN Browser again
//        driver.switchTo().window(driver.getWindowHandle());
//
//
//        // Approach 2 : Switch to Child browser popup using List Collection based on Index logic
//        ArrayList<String> address1 = new ArrayList<String>( driver.getWindowHandles() ) ;
//
//        //driver reference is switched to child browser
//        // After this, All actions called through driver. will be performed on Child Browser
//        driver.switchTo().window(address1.get(1)) ; // Switched to Child Browser
//
//        // Switch back to main page again
//        // After this, All actions called through driver. will be performed on MAIN Browser again
//        driver.switchTo().window(address1.get(0)) ;// Switched back to Main Browser again
//
//
        // Task
        // 1 Check differance of : close() and  quit() methods of WebDriver
        // 2 For Main Browser -> Child Browser -> Child Of Child Browser
           //  Find the index logic for this 3 browsers
           //  We need to call driver.getWindowHandles() 2 times means need to create the ArrayList 2 times
           //  So, when 2nd time when we call getWindowHandles(), then check the index logic
             ArrayList<String> address_2 = new ArrayList<String>( driver.getWindowHandles() ) ;
             // Check total address received are - 2 or 3
             // If you get 3 address -> check the index logic of Mian Browser, Child Browser, Child or Child browser
             // Switch to each adress uisng index and then get the URL and print it, based URL check the index logic
             //  0,1,2
    }
}
