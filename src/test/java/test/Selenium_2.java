package test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Selenium_2 {

    public static void main(String[] args) throws InterruptedException {

        // WebDriver - It is an interface used to perform the action on browser
        // WebElement - It is an interface used to perform the action on element present on the application opened in the browser

        // In old version System.setProperty() was required,
        // but it was no longer needed from selenium version 4.8.0 and later
        // System.setProperty("browser key", "path of exe file/ browser");
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\test\\chromedriver.exe");

        // While creating the object of ChromeDriver (i.e. browser class), the browser window will launch/open
        // If we create the multiple objects then multiple browsers will launch
        // WebDriver driver =new ChromeDriver();  // can be result based on object reference
        WebDriver driver_1 =new ChromeDriver();
        WebDriver driver_2 = new ChromeDriver();
        new ChromeDriver();
        new ChromeDriver();   // can not reuse to open the URL

        // get method is used to open the URL in the browser
        // driver.get("https://www.selenium.dev/");  // only used to open the URL / launch the application
        driver_1.get("https://www.facebook.com/");
        driver_2.get("https://www.amazon.in/");

        Thread.sleep(3000); // 3 Sec delay

        WebDriver driver =new ChromeDriver();

        // What is the difference between get() and navigate()
        // What is get and navigate

        // get method is used to open the URL in the browser
        driver.get("https://www.selenium.dev/");  // only used to open the URL / launch the application
        Thread.sleep(3000); // 3 Sec delay

        // navigate method is used to open the URL / launch the application
        // and also to perform forward, back, and refresh operations.

        // navigate().to(url) =>  method is used to open the URL in the browser
        driver.navigate().to("https://www.facebook.com/");
        Thread.sleep(3000); // 3 Sec delay

        // navigate().back();  => used to perform the browser back operation (click on back arrow button)
        driver.navigate().back();    // Used to click the back button
        Thread.sleep(3000); // 3 Sec delay

        // navigate().forward();  => used to perform the browser forward operation (click on forward arrow button)
        driver.navigate().forward(); // Used to click the forward button
        Thread.sleep(3000); // 3 Sec delay

        // navigate().forward();  => used to perform the browser forward operation (click on forward arrow button)
        driver.navigate().refresh(); // Used to click the refresh button
    }
}


