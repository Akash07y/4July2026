package test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Selenium_10 {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://www.amazon.in/");
        Thread.sleep(5000);

        Actions act = new Actions( driver );

        WebElement mobileLink = driver.findElement(By.xpath("//a[contains(text(),'Mobiles')]"));
        WebElement searchBox = driver.findElement(By.cssSelector("input#twotabsearchtextbox"));

        act.dragAndDrop(mobileLink, searchBox).perform();
        // OR
        act.moveToElement(mobileLink).clickAndHold().moveToElement(searchBox).release().build().perform();





//        WebElement accList = driver.findElement(By.xpath("//span[contains(text(),'Account & Lists')]"));
//        WebElement yourOrder = driver.findElement(By.xpath("//span[contains(text(),'Your Orders')]"));
//
//        Actions act = new Actions( driver );
//
//        Thread.sleep(3000);
//        act.moveToElement(accList).perform();
//        Thread.sleep(3000);
//        act.moveToElement(yourOrder).perform();
//        Thread.sleep(3000);
//        act.click().perform();
//        // OR
//        act.moveToElement(accList).moveToElement(yourOrder).click().build().perform();



//        WebElement username = driver.findElement(By.cssSelector("input[name='username']"));
//        username.sendKeys("Admin");

//
//        // How to perform Mouse Action
//
//        // 1. Create the object of Actions class and passed the WebDriver type argument
//        //                                     OR passed the browser reference
//        Actions act = new Actions( driver );
//
//        // 2. Actions class contains the methods which can perform the mouse actions
//        act.click();          // Left click
//        act.doubleClick();    // Left double click
//        act.contextClick();   // Right Click
//        act.moveToElement(username);  // Move the mouse focus/control to target WebElement given in argument
//        act.clickAndHold();   // Left Click and hold the button
//        act.release();        // Release the button
//        act.dragAndDrop(source, target); // drag the source WebElement and drop it on Target WebElement
//        act.build();          // Used to combine the multiple Mouse Action in single line
//        act.perform();        // Used to execute the mouse actions on the browser
//
//        act.moveToElement(username).click().build().perform();
//            // OR
//        act.moveToElement(username).perform();
//        act.click().perform();



        // Task :
        // 1. Check drang and drop on multiple web application
        //    Find one where it's not working and observe the behavior.

        // 2. Find the website for multi selectable drop down
        //    Check select and desent the multiple dropdown.

        // 3. Practice Dynamic WebElement Handling





    }
}
