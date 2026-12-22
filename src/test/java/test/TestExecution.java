package test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;
import pom.HomePage;

public class TestExecution {

    static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://amezon.in");

        HomePage homePage = new HomePage(driver);  // driver_1 = driver = new ChomreDriver()


        homePage.sendInputToSearchBar("mobile");


        SoftAssert soft = new SoftAssert();

        Assert.assertEquals(10,10);
        Assert.assertNotEquals(10, 10);
//        Assert.assertTrue();
//        Assert.assertFalse();
        Assert.fail();

        soft.assertEquals(10, 10);
        soft.assertNotEquals(10, 10);
//        soft.assertTrue();
//        soft.assertFalse();
        soft.fail();
        soft.assertAll(); // Apply all softb assert result

    }
}

// I login to the application
// Feature File - Gerkin Lang
// StepDefination
// POM Class
// BDD - Cucumber
// TestNG / JUnit
//

// TestNG :
// Asserstion
// Anitations
// Keywords
