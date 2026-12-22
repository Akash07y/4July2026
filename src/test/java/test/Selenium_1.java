package test;

import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;

public class Selenium_1 {

    public static void main(String[] args) {

        // WebDriver - all the methods in webDriver interfce are used to controle the broser
        WebDriver driver = new ChromeDriver() ; // 10

        // Why we dont create the object of browser class directly, i.e. ChromeDriver ?
        // Cant perform cross browser testing with this
        ChromeDriver driver_5 = new ChromeDriver();

        // Why we dont Up cast the object of browser class (ChromeDriver)  to SearchContext
        // SearchContext has only 2 methods - findElement() and findElements()
        SearchContext driver_1 = new ChromeDriver();
        // driver_1.get("https://www.selenium.dev/");

        // Why we dont Up cast the object of browser class (ChromeDriver)  to RemoteWebDriver
        // Standared practice - prefers WebDriver
        // RemoteWebDriver implements wultiple interfaces like WebDriver, WebElement, TackesScreenshot, JavascriptExecutor
        RemoteWebDriver driver_2 = new ChromeDriver();  // 50
        driver_2.get("https://www.selenium.dev/");

        // Why we can't create the object of RemoteWebDriver ?
        // We dont create the objevt of RemoteWebDriver
        // 1. It dont have browser specific configrutaion
        // 2. Zero Argument constructor can not call - its access specifier is protected
        // RemoteWebDriver driver_3 = new RemoteWebDriver();  // 50

        // Wht we dont create the objevt of RemoteWebDriver ?
        // We can call the public contrictor RemoteWebDriver( Capabilitie capabilitie )
        // and we need to passed the onject of browser specific seeting in the argument of this constuctor
        // Object of Options classes can be passed in this constrictor

        // Object of RemoteWebDriver is used to perform HeadLess browser testing
        ChromeOptions option = new ChromeOptions();
        option.addArguments("driver_maxn");
        option.addArguments("driver_maxn");
        RemoteWebDriver driver_3 = new RemoteWebDriver(option);

        driver.get("https://www.selenium.dev/");

    }
}

// Task - For Next 5 Days
// Find the At least 10 WebSites/ application (with somehow different domain ecommerce, social media, etc)
// This application should NOT have Security which can block automation like - OTP/ Capcha / Im not a Robot, etc.....
// White the manual TC for the application
// Each application should have 10 TC


// WebDriver - 1
// Locator
// WebElement - method - 2
// Specials handling - POpup iframe - 1W

// Framerelated topic
// POM