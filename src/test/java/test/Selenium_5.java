package test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Selenium_5 {

    // Pass object of any browser class in the argument and use the same script
    // Common code/script used in diffrent browser.
    void script (WebDriver driver) throws InterruptedException {
        driver.get("https://www.amazon.in/");
        String title = driver.getTitle();
        String url = driver.getCurrentUrl();
        Thread.sleep(5000);
        driver.quit();
    }

    // Can not use same script with multiple browser
    // Duplicae code i.e. code inside method is duplicate
    void script_1 (ChromeDriver driver) throws InterruptedException {
        driver.get("https://www.amazon.in/");
        String title = driver.getTitle();
        String url = driver.getCurrentUrl();
        Thread.sleep(5000);
        driver.quit();
    }

    void script_2 (EdgeDriver driver) throws InterruptedException {
        driver.get("https://www.amazon.in/");
        String title = driver.getTitle();
        String url = driver.getCurrentUrl();
        Thread.sleep(5000);
        driver.quit();
    }

    void script_3 (FirefoxDriver driver) throws InterruptedException {
        driver.get("https://www.amazon.in/");
        String title = driver.getTitle();
        String url = driver.getCurrentUrl();
        Thread.sleep(5000);
        driver.quit();
    }

    public static void main(String[] args) throws InterruptedException {
        Selenium_5 x = new Selenium_5();

        // Cross Browser testing using Up casting
        // Pass object of any browser class in the argument and use the same script
        x.script( new ChromeDriver() );
        FirefoxDriver firefox = new FirefoxDriver();
        x.script(firefox);
        x.script( new EdgeDriver() );

        // Cross Browser testing using object of browser class
        // Can not use same script with multiple browser
        x.script_1(new ChromeDriver() );
//        x.script_1(new FirefoxDriver() );  // Not allowed
//        x.script_1(new EdgeDriver() );     // Not allowed

        // Can not use same script with multiple browser
        x.script_1(new ChromeDriver() );
        x.script_2(new EdgeDriver() );
        x.script_3(new FirefoxDriver() );
    }
}




