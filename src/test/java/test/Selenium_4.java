package test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Selenium_4 {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();

        driver.get("https://www.selenium.dev/");

        driver.manage().window().maximize();

        // close() => used to close the current tab/browser where selenium is focused
        driver.close();

        // quit() => used to close the all browsers/tab open by selenium
        driver.quit();

        // Below are also the methods of WebElement
        driver.getPageSource();
        driver.getWindowHandle();
        driver.getWindowHandles();
        driver.switchTo();
    }
}

// Selenium Exception Notes :
// 1. Exception Name : NoSuchElementException
// 2. Reason - Why / How it occurred : Wrong locator / Page loading issue
// Exception Handling (If needed) : NA
// Solution - How you overcome it : Correct the locator / Add the delay or wait.

