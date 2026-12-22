package test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Selenium_9 {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        Thread.sleep(3000);
        // WebElement - It's an interface used to perform the action on web-element present on the browser/application

        WebElement username = driver.findElement(By.cssSelector("input[name='username']"));
        username.sendKeys("Admin");

        // How to handle the drop-down / list-box

        // Dorpdown with Select tagname
            // Tagname - 'select'
            // Sub Element / options - Tagname - 'option'
            // Attribute - value
            // Visile option - HTML Text

        // Create the WebLement of dropdown having select tagname
        WebElement countryCode = driver.findElement(By.cssSelector("select#claim-input-dropdown-select-element"));

        // Create the object of Select class
        Select s = new Select(countryCode);

        s.selectByIndex(6);  // Tagname => (HTML index of option - 1)  -> index = 0,1,2,3......
        s.selectByValue("AG");   // Attribute - value => value (data) of value attribute
        s.selectByVisibleText("India +91"); // HTML text
        // added in 4.0.0
        s.selectByContainsVisibleText("India"); // HTML text - partial text

//        WebElement month = driver.findElement(By.cssSelector("select#claim-in-select-element"));
//        s = new Select(month)
//        s.selectByValue();

        // 1. try with select tangame
        // 2. try with customise drop down
        // Customise dropdown - dropdown without select tagname

        // Multi selectable dropdown
    }
}
