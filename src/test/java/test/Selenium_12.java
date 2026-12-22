package test;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import java.io.IOException;

public class Selenium_12 {

    public static void main(String[] args) throws InterruptedException, IOException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://demo.automationtesting.in/Alerts.html");
        Thread.sleep(3000);

        WebElement alertExample = driver.findElement(By.xpath("//a[contains(text(), 'Alert with Textbox')]"));
        alertExample.click();
        Thread.sleep(3000);

        WebElement clickButton = driver.findElement(By.cssSelector("button[class='btn btn-info']"));
        clickButton.click();
        Thread.sleep(3000);

        // Handling Alert popup
        Alert altPopup = driver.switchTo().alert() ;

        String text = altPopup.getText();

        System.out.println(text);
        Thread.sleep(3000);

        altPopup.sendKeys("Velocity");
        Thread.sleep(5000);

        altPopup.accept();





        // How to Handle the Alert popup

        // Alert popup appeared
        // Switch Selenium focu from main page to alert popup
//        Alert alt = driver.switchTo().alert() ;
//
//        // Using below methods of Alert Interface perform the action on alter popup
//
//        alt.accept();  // Click on Positive action button - YES, Accept, Continue, OK
//        alt.dismiss(); // Click on Negative action button - NO, Denied, Cancel, Back
//        String value = alt.getText(); // Get the text present on alter popup
//        alt.sendKeys("Test Data"); // Send the data on alert popup
//
//        // Alert handling in single line, if only one action needs to be performed
//        driver.switchTo().alert().accept();


        // Task : Find the exception in below situation
        // 1. switch to alert when there i no alert popup
        // 2. Alert popup is on screen and without handling alter popup click on any element from main page

    }

}
