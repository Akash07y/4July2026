package test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Selenium_8 {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        Thread.sleep(3000);
        // WebElement - It's an interface used to perform the action on web-element present on the browser/application

        WebElement username = driver.findElement(By.cssSelector("input[name='username']"));
        username.sendKeys("Admin");

        WebElement password = driver.findElement(By.cssSelector("input[name='password']"));
        password.sendKeys("admin123");

        WebElement login = driver.findElement(By.cssSelector("button[type='submit']"));
        login.click();
        Thread.sleep(5000);

        WebElement myInfo = driver.findElement(By.xpath("(//a[@class='oxd-main-menu-item'])[6]"));
        myInfo.click();
        Thread.sleep(5000);
                                                                            //  a[text()='Personal Details']
        WebElement personalInfoTab = driver.findElement(By.cssSelector("a[class='orangehrm-tabs-item --active']"));
        WebElement firstName = driver.findElement(By.cssSelector("input[name='firstName']"));

//        getText( => used to get the html text present on the element
//        String text = password.getText();
//
//        getAttribute() => used to get the attribute value of attribute name passed in the argument
//        String attributeValue = password.getAttribute("attribute name");

        String personalInfoText = personalInfoTab.getText();
        System.out.println(personalInfoText);

        String attributeValue = firstName.getAttribute("placeholder");
        System.out.println(attributeValue);

        // getTagName() => used to get the teagnme of the element
        String tagname = firstName.getTagName();
        System.out.println(tagname);

        System.out.println("=========================");

        WebElement personalDetailsTab = driver.findElement(By.xpath("//button[@type='submit']"));

        // getCssValue() => used to get the CSS value of the element
        // CSS values - color, backgroundColour, font-size, font-family
        String backgroundColour = personalDetailsTab.getCssValue("background-color");
        String color = personalDetailsTab.getCssValue("color");
        String font_size = personalDetailsTab.getCssValue("font-size");

        System.out.println("background Colour = " + backgroundColour);
        System.out.println("Colour = " + color);
        System.out.println("font size = " + font_size);
    }
}
