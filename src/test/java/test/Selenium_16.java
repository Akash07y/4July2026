package test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class Selenium_16 {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://www.amazon.in/");
        // driver.get("https://www.facebook.com/");

        // used to find/locate the multiple web elements having SAME locator
        List<WebElement> eles = driver.findElements(By.xpath("//div[@role='listitem']//a[@role='button']/i/span")) ;

        WebElement E1 = eles.get(1);
        E1.sendKeys();
        E1.click();
        E1.getText();

        for(int i =0 ; i < eles.size() ; i++)
        {
            String rating = eles.get(i).getText();
            System.out.println(rating);
        }

        // Task - 1
        // How to validate broken link
          // Link - tagname a / link
          // attribute = href
        // href value is blank (no data) then link is broekn
        // getAttribute() - null, black, entry ?
        // if the data is null or blank then link is broken

        // Task - 2
        // How to validate broken image
          // image - tagname - img
          // attribute = src
        // src value is blank (no data) then image is broken
        // getAttribute() - null, blank, entry ?
        // if the data is null or blank then image is broken

    }
}
