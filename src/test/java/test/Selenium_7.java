package test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Selenium_7 {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

//        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
//        Thread.sleep(3000);
//        // WebElement - It's an interface used to perform the action on web-element present on the browser/application
//
//        WebElement username = driver.findElement(By.cssSelector("input[name='username']"));
//        username.sendKeys("Admin");
//
//        WebElement password = driver.findElement(By.cssSelector("input[name='password']"));
//        password.sendKeys("admin123");
//
//        WebElement login = driver.findElement(By.cssSelector("button[type='submit']"));
//        login.click();
//        Thread.sleep(5000);
//
//        WebElement myInfo = driver.findElement(By.xpath("(//a[@class='oxd-main-menu-item'])[6]"));
//        myInfo.click();
//        Thread.sleep(5000);
//
//        WebElement maleCheckButton = driver.findElement(By.xpath("(//input[@type='radio'])[1]"));
//       // maleCheckButton.click();
//
//        boolean result = maleCheckButton.isSelected() ;
//
//        if(result==true)
//        {
//            System.out.println("Male radio button is slected");
//            System.out.println("Test Pass");
//        }
//        else
//        {
//            System.out.println("Test Failed");
//        }
//
//        Thread.sleep(5000);
//
//        WebElement femaleCheckButton = driver.findElement(By.xpath("(//input[@type='radio'])[2]"));
//       // femaleCheckButton.click();
//
//        result = femaleCheckButton.isSelected() ;
//
//        if(result==false)
//        {
//            System.out.println("Female radio button is not selected");
//            System.out.println("Test Pass");
//        }
//        else
//        {
//            System.out.println("Test Failed");
//        }
//
//        WebElement adminPage = driver.findElement(By.xpath("(//a[@class='oxd-main-menu-item'])[1]"));
//        adminPage.click();
//        Thread.sleep(5000);
//
//        WebElement selectAdmin = driver.findElement(By.xpath("(//i[@class='oxd-icon bi-check oxd-checkbox-input-icon'])[3]"));
//       // selectAdmin.click();
//
//        result = selectAdmin.isSelected(); // false
//
//        if(result == true)
//        {
//            System.out.println("It is already selcted");
//        }
//        else
//        {
//            selectAdmin.click();
//        }
//        Thread.sleep(5000);
//
//        result = selectAdmin.isSelected(); // true
//        // OR
//        if(result == false)
//        {
//            selectAdmin.click();
//        }
//        Thread.sleep(5000);
//
//        result = selectAdmin.isSelected(); // true
//        // Or
//        if( ! (result == true) )
//        {
//            selectAdmin.click();
//        }
//        Thread.sleep(5000);
//
//        result = selectAdmin.isSelected(); // true
//        // Or
//        if( result != true )
//        {
//            selectAdmin.click();
//        }


        driver.get("https://www.instagram.com/?hl=en");
        Thread.sleep(5000);

        WebElement username = driver.findElement(By.cssSelector("input[name='email']"));
        WebElement password = driver.findElement(By.cssSelector("input[name='pass']"));
        WebElement loginButton = driver.findElement(By.xpath("//div[@aria-label='Log In']"));
        WebElement loginButton_1 = driver.findElement(By.xpath("//div[@aria-label='Log In']/div"));
        WebElement loginButton_2 = driver.findElement(By.xpath("//div[@aria-label='Log In']/div/div"));
        WebElement loginButton_3 = driver.findElement(By.xpath("//div[@aria-label='Log In']/div/div/div[1]"));
//        WebElement loginButton_4 = driver.findElement(By.xpath("//div[@aria-label='Log In']/div/div/div[2]"));
        WebElement loginButton_5 = driver.findElement(By.xpath("//div[@aria-label='Log In']/div/div/div/span"));

        boolean result =  loginButton.isEnabled();
        System.out.println(result);

        result =  loginButton_1.isEnabled();
        System.out.println(result);

        result =  loginButton_2.isEnabled();
        System.out.println(result);

        result =  loginButton_3.isEnabled();
        System.out.println(result);
//
//        result =  loginButton_4.isEnabled();
//        System.out.println(result);

        result =  loginButton_5.isEnabled();
        System.out.println(result);


        Thread.sleep(5000);
       // boolean result =  loginButton.isEnabled();
        System.out.println(result);

        if(result == false)
        {
            username.sendKeys("dsgfgfg");
            password.sendKeys("jhbhjdhjvfhjdv");
        }

        Thread.sleep(5000);
        result =  loginButton.isEnabled();
        System.out.println(result);

        if(result == true)
        {
            loginButton.click();
        }


//        WebElement ele = driver.findElement(By.xpath("dvdv"));
//
//        ele.click();
//        ele.sendKeys();
//
//        // Used to verify if the element is displayed / hide
//        // Specifically used for Hidden element
//        ele.isDisplayed(); // ?
//            // True -> Element is displayed
//            // False -> Element is NOT displayed / hide
//
//        // Used to check if the element id enabled  or disabled
//        // Specifically used for by default disabled element
//        ele.isEnabled();   // ?
//            // True -> Element is enabled
//            // False - Element is disabled
//
//        // Used to verify if the checkbox / radio buttons is selected or not
//        // Used for Check boxes and radio buttons
//        ele.isSelected();  // ?
//            // True -> Checkbox is selected
//            // False -> Checkbox is not selected

    }
}
