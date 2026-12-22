package test;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Selenium_3 {
    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.get("https://www.selenium.dev/");

        Thread.sleep(5000) ;
        // getTitle() => It is used to get the title of the page present in the browser
        String title = driver.getTitle();
        System.out.println(title);

        // getCurrentUrl() => It is used to get the current url present in the browser
        String url = driver.getCurrentUrl();
        System.out.println(url);

        // To maximize / full screen the browser window
        driver.manage().window().maximize();   // method chaining -> call methods one after another followed by .(dot)

        Thread.sleep(5000) ;

//        To minimize / full screen the browser window

//        Explanation for maximize(), minimize(), setPosition(), setSize()
//        To maximize the browser we need to call maximize() method from Window interface
//
//        To get the Window interface we need top call window() method from Options Interface
//        OR - To get the object to call maximize() method we need to call window() method from Options interface
//
//        To get the Options interface we need top call manage() from Options WebDriver
//        OR - To get the object to call window() method we need to call manage() method from WebDriver interface

        driver.manage().window().maximize();

        driver.manage().window().minimize();

        // Famous Interactive Question in past => How to minimize the browser ?

        // Till the selenium version 3.141.59, we can't minimize the browser
        // as minimize method was not present in selenium till this version

        // On version 4.0.0 the minimize method is get added in selenium
        // so we can minimize the on V4.0.0 and above using below code
        driver.manage().window().minimize();

        // Selenium is upgrading its library for Desktop based application - Winium => Windows + Selenium
        // Type of application
        // Desktop Based / Stand alone  => minimize() is required.
        // Web Based  -  minimize() is not required, as it don't have any use
        // Mobile
        // API

        // How to Change the size of the nrowser
        // To change the size of the browser we need to call the setSize() method
        // it accept the Dimension type argument
        // so, we create the object od Dimension class which accepts the (int, int) arguments i.e. Width and Height of the browser window
        Dimension d = new Dimension(300, 600  ) ; // Pixel W x H
        driver.manage().window().setSize( d );
        Thread.sleep(5000) ; // Delay 5 sec

        Point p = new Point( 600, 300 ); // Pixel x,y
        driver.manage().window().setPosition( p );

    }
}
