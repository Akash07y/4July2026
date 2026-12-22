package AmezonScripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TestOne {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://www.amazon.in/");
        Thread.sleep(2000);

        WebElement searchBox = driver.findElement(By.cssSelector("#twotabsearchtextbx"));
        searchBox.sendKeys("Mobile");

//        WebElement searchButton = driver.findElement(By.cssSelector("#twotabsearchtextbox"));
//        searchButton.click();

        WebElement careearLink = driver.findElement(By.linkText("Careers"));
        careearLink.click();

        // Page 2
        WebElement student = driver.findElement(By.xpath("//a[@aria-label='Student opportunities']"));
        student.click();

        // Page 3
        WebElement openUniversity = driver.findElement(By.xpath("//div[text()='Find open university roles']"));
        openUniversity.click();

        driver.quit();
    }
}













