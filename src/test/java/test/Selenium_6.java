package test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Selenium_6 {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://www.selenium.dev/");

        // Code 1
        String locator = "(//a[@class='nav-link'])[1]" ;  // Address of the WebElement on UI
        By by = By.xpath(locator);   // Create the object of address
        WebElement ele_download_link = driver.findElement(by); // locate and create the object for the specific WebElement
        ele_download_link.click();  // performing action on WebElement

        // Code 2
        By by_1 = By.xpath("//input[@aria-label=\"Search Amazon.in\"]");
        WebElement ele_download_link_1 = driver.findElement(by_1); // locate and create the object for the specific WebElement
        ele_download_link.click();  // performing action on WebElement

        // Code 3 - Best practice
        WebElement ele_download_link_2 = driver.findElement( By.xpath("//input[@aria-label='Search Amazon.in']") );
        ele_download_link_2.click();
        ele_download_link_2.getText();

        // Code 4
        driver.findElement( By.xpath("(//a[@class='nav-link'])[1]") ).click();
        driver.findElement( By.xpath("(//a[@class='nav-link'])[1]") ).getText();
    }
}

