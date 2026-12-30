package pom;

import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;

import java.time.Duration;
import java.util.ArrayList;

public class LoginPage {

        // Private Variables - Declaration
        @FindBy(xpath = "input[id='twotabsearchtextbox']")
        private WebElement searchBar ;

        @FindBy(css = "input#nav-search-submit-button")
        private WebElement searchButton ;

        @FindBy(css = "a[data-csa-c-slot-id='nav-link-accountList']")
        private WebElement accListLink ;

        private String accAndList = "a[data-csa-c-slot-id='nav-link-accountList']" ;

        @FindBy(css = "a#nav-cart")
        private WebElement cartLink ;

        @FindBy(css = "a#nav-cart")
        private WebElement wishList ;

        @FindBy(css="#nav-link-accountList a[data-nav-role='signin']")
        private WebElement signInButton ;

        @FindBy(css="#nav-link-accountList a[data-nav-role='signin']")
        private WebElement day ;

        @FindBy(css="#nav-link-accountList a[data-nav-role='signin']")
        private WebElement month ;

        @FindBy(css="#nav-link-accountList a[data-nav-role='signin']")
        private WebElement year ;

        @FindBy(css="iframe[id='card']")
        private WebElement cartIframe ;


        @FindBy(css="iframe[id='card']")
        private WebElement shadowHost_accAndList ;

    @FindBy(css="a[data-csa-c-content-id='nav_cs_apay']")
    private WebElement amezonPayOption ;

    @FindBy(css="a[data-csa-c-content-id='nav_cs_apay']")
    private WebElement productName ;

    @FindBy(css="a[data-csa-c-content-id='nav_cs_apay']")
    private WebElement productPrice ;

    @FindBy(css="a[data-csa-c-content-id='nav_cs_apay']")
    private WebElement productColor ;

    @FindBy(css="a[data-csa-c-content-id='nav_cs_apay']")
    private WebElement productSize ;


        private WebDriver driver ;
        private WebDriverWait wait ;
        Actions actions ;

        // Public Constrictor - Initialize the Variable
        public LoginPage(WebDriver driver) {  // driver_1 = driver = new ChomreDriver()

            this.driver = driver ;
            // this.wait = new WebDriverWait(this.driver, Duration.ofSeconds(50));
            this.actions = new Actions(driver);

            // Used to initialize the all WebElements declared in this class
            PageFactory.initElements(driver, this);  // searchContex = driver_1 = new ChomreDriver()
        }

        public void clickCheckout(){

            try
            {
                wait.until(ExpectedConditions.elementToBeClickable(amezonPayOption));
                Assert.assertTrue(false);
                wait.until(ExpectedConditions.visibilityOf(amezonPayOption));
                Assert.assertNotEquals(amezonPayOption.getText(), "Amezon Pay");
                amezonPayOption.click();
                amezonPayOption.sendKeys("Test");
            }
            catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
        public void verifyPage(){
            try {
                SoftAssert softAssert = new SoftAssert();

                Assert.assertEquals(driver.getCurrentUrl(), "https://www.amazon.in/ref=nav_logo");
                softAssert.assertEquals(driver.getTitle(), "Online Shopping site in India: Shop Online for Mobiles, Books, Watches, Shoes and More - Amazon.in");

                wait.until(ExpectedConditions.visibilityOf(amezonPayOption));
                softAssert.assertEquals(amezonPayOption.isDisplayed(), true);
                softAssert.assertEquals(amezonPayOption.getText(), "Amazon Pay");

                softAssert.assertAll();
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }

        public void verifyProdutDetail(){
            SoftAssert softAssert = new SoftAssert();

           Assert.assertEquals(productName.getText(), "Apple iPhone 16 128 GB: 5G Mobile Phone with Camera Control, A18 Chip and a Big Boost in Battery Life."
                                                              + " Works with AirPods; Ultramarine");
            softAssert.assertEquals(productPrice.getText(), "90000");
            softAssert.assertEquals(productColor.getText(), "Blue");
            softAssert.assertEquals(productSize.getText(), "12GB");

        }

        public void clickOnamezonPayOption(){
            try
            {
                wait.until(ExpectedConditions.visibilityOf(amezonPayOption));
                Assert.assertEquals(amezonPayOption.getText(), "Amezon Pay");
                amezonPayOption.click();
            }
            catch (Exception e) {
                throw new RuntimeException(e);
            }
        }


}
