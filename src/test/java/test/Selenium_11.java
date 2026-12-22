package test;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import java.io.File;
import java.io.IOException;

public class Selenium_11 {

    public static void main(String[] args) throws InterruptedException, IOException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://www.amazon.in/");
        // driver.get("https://www.facebook.com/");
        Thread.sleep(5000);

        // How to capture the  screenshot
        // We need to referance type cast WebDriver into TakesScreenshot
        // OR
        // We need to upcast ChromeDriver into TakesScreenshot with the help of driver (WebDriver referance)
        TakesScreenshot t = (TakesScreenshot) driver;

        // Capture the Visible area of the application in the browser
        File source = t.getScreenshotAs(OutputType.FILE);

        File dest = new File("D:\\Automation\\Screenshots\\2026\\4th July Batch\\Test\\TestCase100.png");

        // FileUtils.copyFile(); // FileUtils is removed
        FileHandler.copy(source, dest);

        // For name change
        for (int i = 0 ; i < 5 ; i++) {

            // Capture the Visible area of the application in the browser
            File source1 = t.getScreenshotAs(OutputType.FILE);
            File dest1 = new File("D:\\Automation\\Screenshots\\2026\\4th July Batch\\Test\\TestCase200" + i + ".png");
            FileHandler.copy(source1, dest1);
            Thread.sleep(2000); // 2000 ms => 2 Sec
        }

        // Image name change -
        // 1. random number / string generator
        // 2. system date and time

        // Task
        // 1. how to genarteb the randon number / string in java
        // TestCase 5679456648

        // 2. How to get the system data and time in java (date format)
        // Not allowed by OS => TestCase 22/10/2026 8:25:56    => /\ : not allowd in image
        // Possible format for image name
        // TestCase 22-10-2026 082556
        // TestCase 22-10-2026 08 25 56
        // TestCase 22102026082556





        // What is JavascriptExecutor
        // How perform the java script action
        // How to scroll-down the application
        // How to perform scroll-down

        WebElement link = driver.findElement(By.xpath("(//span[text()='Sign in'])[2]"));

        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript("arguments[0].scrollIntoView(true);", link ) ; // Scroll Down

        js.executeScript("window.scrollBy(0, -500)") ; // Scroll Up - To perform mouse action

        link.click();

        // Methods to perform Scroll Actions

        js.executeScript("window.scrollBy(0, 3000)") ; // Scroll Down

        js.executeScript("window.scrollBy(0, -2000)") ; // Scroll Up

        js.executeScript("window.scrollBy(1000, 0)") ; // Scroll Right

        js.executeScript("window.scrollBy(-1000, 0)") ; // Scroll Left

        // Scroll down until the target Web Element i.e. 'link' is displayed.
        js.executeScript("arguments[0].scrollIntoView(true);", link ) ;

    }
}
