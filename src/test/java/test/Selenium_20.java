package test;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.*;

import java.io.IOException;
import java.time.Duration;
import java.util.concurrent.TimeUnit;
import java.util.function.Function;

public class Selenium_20 {

    public static void main(String[] args) throws IOException {

        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();

        driver.get("https://www.w3schools.com/html/html_tables.asp");

        // Selenium Waits

        // delay and Wait
        // delay -> Fixed time to pause the script -> Thread.sleep(5000);
        // wait -> Waiting to make certain condition to be true -> Wait till page load, wait till element to be displayed
        // Wait for 5 sec to displayed Login Button
        // If button displayed in 3 sec then waiting will be over

        // Wait ->  Total/Maximum Waiting Time  + Condition + Frequency (Checking condition)

        // Types of Waits in Selenium
        // Type               What can be changed  by user                               Fixed
        // Implicit Wait => Total/Maximum Waiting Time                                   Condition + Frequency
        // Explicit Wait => Total/Maximum Waiting Time  + Condition                      Frequency
        // Fluent Wait   => Total/Maximum Waiting Time  + Condition + Frequency          NA

        //  // Implicit Wait => Total/Maximum Waiting Time

        // Deprecated in 4.0.0 | Used in 3.x.x version
        // driver.manage().timeouts().implicitlyWait(long time, TimeUnit timeUnit);
        // driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS); // 10 Sec
        // driver.manage().timeouts().implicitlyWait(2000, TimeUnit.MILISECONDS); // 2000 mSec => 2Sec

        // New Method added on 4.0.0 and removed in later version.
        // driver.manage().timeouts().implicitlyWait(Duration duration);

        // Important point if Implicit Waits :
        // Implicit Wait is applicable to the all element on the browser
        // It is applicable through-out the browser
        // it is applicable to the all pages of the browser
        // Condition - Visibility of Element
        // driver.manage().timeouts().implicitlyWait(Duration duration);
        // driver.manage().timeouts().implicitlyWait(Duration.ofMillis(5000)); // 5000 mSec -> 5 Sec
        // driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10)); // 10 Sec

        // Example :
        //      driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        // Total/Maximum Waiting Time => User Define - 10Sec
        // Condition -> Fixed => Visibility of Element i.e. Ignore the NoSuchElementException
        // Frequency -> 2 Times in given waiting time
        // 0 Sec -> 1st attempt    AND  aftr 10 Sec -> 2nd Attempt

        // If element find in 1st attempt then no implicit waiting time is applied, No waiting
        // If element is NOT find in 1st attempt then implicit wait will apply/act and waiting is started

        // Execution:
        //Step 1 :  1 attempt -> Find the element on browser -> Result NoSuchElementException
        //Step 2 : Ignore the Exception and Wait apply -> Waiting Time Start -> Wait for give waiting time i.e. 10 Sec
        //Step 3 : After Waiting Time Over : 10 Sec is passed - Serch the element again
        // 2nd attempt -> Find the element on browser
        // Result -> Locator is mattched - Element is Found -> Store the WebElement and go to next line
        // Result ->  Result NoSuchElementException -> Throw the execptiopn and stop the execution
        //       WebElement UserName = driver.findElement(By.xpath("//input[@id='username']"));

        // Execution:
        //Step 1 :  1 attempt -> Find the element on browser -> Result NoSuchElementException
        //Step 2 : Ignore the Exception and Wait apply -> Waiting Time Start -> Wait for give waiting time i.e. 10 Sec
        //Step 3 : After Waiting Time Over : 10 Sec is passed - Serch the element again
        // 2nd attempt -> Find the element on browser
        // Result -> Locator is mattched - Element is Found -> Store the WebElement and go to next line
        // Result ->  Result NoSuchElementException -> Throw the execptiopn and stop the execution
//        WebElement password = driver.findElement(By.xpath("//input[@id='password']"));

        // Execution:
        //Step 1 :  1 attempt -> Find the element on browser -> Result NoSuchElementException
        //Step 2 : Ignore the Exception and Wait apply -> Waiting Time Start -> Wait for give waiting time i.e. 10 Sec
        //Step 3 : After Waiting Time Over : 10 Sec is passed - Serch the element again
        // 2nd attempt -> Find the element on browser
        // Result -> Locator is mattched - Element is Found -> Store the WebElement and go to next line
        // Result ->  Result NoSuchElementException -> Throw the execptiopn and stop the execution
        //       WebElement loginbutt = driver.findElement(By.xpath("//input[@id='login']"));


        // Explicit Wait : Total/Maximum Waiting Time  and Condition
        // Specific to the WebElement : Need to apply on single  webelement
        // Condition - multiple conditions are supported
        // Frequency is fixed : 500ms (0.5 Sec)
        // Deprecated in 3.x.x and removed in 4.x.x
        //  Wait<WebDriver> wait = new WebDriverWait(driver, 10) ; // 10 Sec / by default second

        // Setting : Total/Maximum Waiting Time
        Wait<WebDriver> wait = new WebDriverWait(driver, Duration.ofSeconds(500));

        // Setting : Condition
        wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("input[id='1233']")));
        wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("input[id='user']")));

        wait = new WebDriverWait(driver, Duration.ofSeconds(60));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("input[id='passowrd']")));

        // Synchronization : Browser speed with Execution speed
        // Matching the browser speed with execution speed is called synchronization
        // Delay - Thread.sleep()
        // Selenium waits

        // Total waiting time 5 sec
        // 0sec  0.5Sec 1Sec  1.5  2   2.5   3   3.5     4    4.5     5

        // Explicit wait
        // Element is load in 2.1sec
        // 0  0.5  1  1.5   2    2.5   ->  400ms loss

        // Fluent  wait  - 1 sec frequency
        // Element is load in 2.1sec
        // 0    1     2      3     -> 900ms loss

        // Fluent  wait  - 100 millisecond frequency
        // Element is load in 2.1sec
        // 0 0.1  0.2   0.3 ... 1....2.0.... 2.1   ->  0 sec

        // Fluent Wait :  Total/Maximum Waiting Time  +  Condition   + Frequency
        // Specific to the WebElement

        Wait<WebDriver> fWait = new FluentWait<WebDriver>(driver)
                .withTimeout(Duration.ofSeconds(20))      // Maximum Waiting Time
                .pollingEvery(Duration.ofSeconds(2))      // Frequency
                .ignoring(NoSuchElementException.class); // Condition

        // It's NOT a Constructor
        WebElement loginButton = fWait.until(new Function<WebDriver, WebElement>() {
            // Temporary implementation of apply method in the signature/argument or Until method
            public WebElement apply(WebDriver driver) {
                WebElement ele = driver.findElement(By.xpath("//input[@id='1233']"));
                return ele;
            }
        });

//
//<T>  apply (<Y>) {
//
//}
//
//void  apply_1 (<Y>) {
//
//}
//
//<T>  apply_1 () {
//
//}
//
//void  apply_1 () {
//
//}

//  Implicit and Explicit wait
// Implicit wait - 10 Sec
// Explcit wait - 30 sec

        Wait<WebDriver> wait1 = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait1.until(ExpectedConditions.elementToBeClickable(By.cssSelector("input[id='1233']")));
        wait1.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("input[id='passowrd']")));

        // the element on which explcit wait is applied
        // on the same element implicit wait is aslo applied when the element is located
        // if expicit wait max time - 30 sec
        // final waiting time is increaed - more than 30 sec
    }
}

