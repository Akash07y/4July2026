package test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.IOException;
import java.util.ArrayList;

public class Selenium_14 {

        public static void main(String[] args) throws InterruptedException, IOException {

            WebDriver driver = new ChromeDriver();
            driver.manage().window().maximize();

            driver.get("https://www.w3schools.com/js/js_popup.asp");
            Thread.sleep(5000);

            WebElement confim = driver.findElement(By.xpath("(//a[text()='Try it Yourself »'])[2]"));
            confim.click();

            ArrayList<String> address = new ArrayList<String>( driver.getWindowHandles() );
            driver.switchTo().window( address.get(1));

            Thread.sleep(3000);

            // What is iframe
            // It a HTML document embedded inside another HTML document is called Iframe

            // How to Handle the Iframe
            // Uising the below methods
            // Switch from Main page to Iframe
//            driver.switchTo().frame(0);    // Iframe index
//            driver.switchTo().frame("iframeResult");  // name or id attribute value
//            WebElement targetFrame = driver.findElement(By.xpath("//iframe[@id='iframeResult']"));
//            driver.switchTo().frame(targetFrame) ;

//            // Switch back from Iframe to Main page or Parent Frame
//            driver.switchTo().parentFrame(); // Switch from any iframe to it's parent frame
//            driver.switchTo().defaultContent(); // Switch back to Main page from any iframe

            WebElement targetFrame = driver.findElement(By.xpath("//iframe[@id='iframeResult']"));

            driver.switchTo().frame(targetFrame) ;


            // Part of iframe
            WebElement tryIt = driver.findElement(By.xpath("//button[text()='Try it']"));
            tryIt.click();
            Thread.sleep(3000);
            driver.switchTo().alert().accept();

            //driver.switchTo().defaultContent();  // Switch back to Main page from any iframe
            driver.switchTo().parentFrame();     // Switch from any iframe to it's parent frame
            // part of Main page
            WebElement getYourWebSite = driver.findElement(By.cssSelector("a#getwebsitebtn"));
            getYourWebSite.click();

            // Task :
            // 1. Search the Nested IframeExample
            // 2. And which to the child of child iframe.
            // 3. Check use of  defaultContent() and parentFrame().

        }
}
