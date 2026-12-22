package test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import java.util.List;

public class Selenium_21 {


    int test(int a )
    {
        for(int i = 0 ; i < a ; i++){

            if(a == 3)
            {
                // break;
                return 0;
            }
        }

        System.out.println("");

        int c = a + 100 ;

        return c ;

        // after brecak come here
    }

    // after return come here i.e.e out of method



    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://www.amazon.in/");
        // driver.get("https://www.facebook.com/");

        WebElement forwardArrow = driver.findElement(By.xpath("foeard"));
        WebElement backArrow = driver.findElement(By.xpath("foeard"));
        WebElement selectedMonthYEar = driver.findElement(By.xpath("foeard"));

        //List<WebElement> dates= driver.findElements(By.xpath("common locator matching to all displyed dates"));
        List<WebElement> dates= driver.findElements(By.xpath("//ul[@aria-label='November 2026']//div[@data-datetype='AVAILABL']"));

        String expectedDate = "16" ;

        for(WebElement date : dates){

            if(date.getText().equals(expectedDate) )
            {
                // date.click();
                new Actions(driver).moveToElement(date).click().build().perform();
                return ;
            }
        }
    }
}
