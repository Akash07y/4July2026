package pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class ResultPage {

    @FindBy(xpath = "fist result option locator")
    private WebElement productName ;

    @FindBy(css="a[data-csa-c-content-id='nav_cs_apay']")
    private WebElement amezonPayOption ;

    @FindBy(css="a[data-csa-c-content-id='nav_cs_apay']")
    private  WebElement productPrice ;

    @FindBy(css="a[data-csa-c-content-id='nav_cs_apay']")
    private WebElement productColor ;

    @FindBy(css="a[data-csa-c-content-id='nav_cs_apay']")
    private WebElement productSize ;

    private WebDriver driver;

    public static String name = "";
    public static String color = "";

    public ResultPage(WebDriver driver) {
        this.driver = driver ;
        PageFactory.initElements(driver, this);
    }

    public void verifySeachResuls(){
        // No of search results - 10
        // Any one results => Product Name is displyed
        // Any one results => Product price is displyed
        // Any one results => Product color  is displyed
        boolean results = productName.isDisplayed();
        Assert.assertTrue(results);

        Assert.assertTrue(productColor.isDisplayed());
    }

    // // Approch 1 and 2
    public String getProductName(){
        try{
            return productName.getText();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public String getProductColor(){
        try{
            return productColor.getText();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    // // Approch 2
    public void getAndSaveProductDetails()
    {
        try{
            name = this.getProductName();
            color = this.getProductColor();

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
