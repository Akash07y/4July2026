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

public class HomePage {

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



    private WebDriver driver ;
    private WebDriverWait wait ;
    Actions actions ;

    // Public Constrictor - Initialize the Variable
    public HomePage(WebDriver driver) {  // driver_1 = driver = new ChomreDriver()

        this.driver = driver ;
        // this.wait = new WebDriverWait(this.driver, Duration.ofSeconds(50));
        this.actions = new Actions(driver);

        // Used to initialize the all WebElements declared in this class
        PageFactory.initElements(driver, this);  // searchContex = driver_1 = new ChomreDriver()
    }

    public void verifyPage(){

        SoftAssert softAssert = new SoftAssert();

        Assert.assertEquals(driver.getCurrentUrl(), "https://amezon.co");
        softAssert.assertEquals(driver.getTitle(), "Card Page");
        softAssert.assertEquals(signInButton.getText(), "Sign In");
        softAssert.assertAll();
    }

    public void userWait(int timeOut){
        this.wait = new WebDriverWait(this.driver, Duration.ofSeconds(timeOut));
    }

    public void testWait(int timeOut){
        this.wait = new WebDriverWait(this.driver, Duration.ofSeconds(timeOut));
    }

    public void testWait123(int timeOut){
        this.wait = new WebDriverWait(this.driver, Duration.ofSeconds(timeOut));
    }

    public void selectDay_ofBirth()
    {
        try{
            //WebDriverWait wait = new WebDriverWait(this.driver, Duration.ofSeconds(30));  // NullPointer Exception this.driver is null
            this.userWait(30);
            this.wait.until(ExpectedConditions.visibilityOf(this.day));

            Select s = new Select(this.day);
            s.selectByVisibleText("15");
        }
        catch(Exception e)
        {
            e.printStackTrace();
            throw e ;
        }
    }

    public void selectMonth_ofBirth()
    {
        try{
            //WebDriverWait wait = new WebDriverWait(this.driver, Duration.ofSeconds(30));
            this.userWait(20);
            this.wait.until(ExpectedConditions.visibilityOf(month));
            Select s = new Select(month);
            s.selectByVisibleText("Aug");
        }
        catch(Exception e)
        {
            e.printStackTrace();
            throw e ;
        }
    }

    public void selectYear_ofBirth()
    {
        try{
            //WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
            this.userWait(50);
            this.wait.until(ExpectedConditions.visibilityOf(year));
            Select s = new Select(year);
            s.selectByVisibleText("2000");
        }
        catch(Exception e)
        {
            e.printStackTrace();
            throw e ;
        }
    }

    public void sendInputToSearchBar(String searchData){
        this.searchBar.sendKeys(searchData);
    }

    public void clickOnSearchBtn(){


        this.searchButton.click();
    }

    public void clickOnCartLink(){

        this.driver.switchTo().frame(this.cartIframe);
        //cartLink.click();
        this.actions.moveToElement(this.cartLink).click().build().perform();

    }

    public String checkStatusOfWishList(){
        return wishList.getAttribute("text");
    }

    public void clickOnWishList(){
        wishList.click();
        ArrayList<String> address = new ArrayList<>(driver.getWindowHandles());
        driver.switchTo().window(address.get(1));
    }

    // Method for specifc logic, in which we used the other method from same class
    public void checkWishListStatusAndGoToCart(){
        String text = this.checkStatusOfWishList();

        if(text.equals("Selected"))
        {
            System.out.println("Wish list is selected");

        }
        else {
            System.out.println("Added to wish list is");

        }
        this.clickOnCartLink();
    }


    public void searchProduct(String searchData) {
        try {
            searchBar.sendKeys(searchData);
            searchButton.click();
        } catch (Exception e) {
            e.printStackTrace();
            throw e ;  // Stop
        }
    }

    public void clickOnAccAndList(){

        SearchContext searchContext = shadowHost_accAndList.getShadowRoot();
        searchContext.findElement(By.cssSelector(accAndList)).click();
      //  accListLink.click();
    }

    public String getAccListText(){
        // return accListLink.getText();
        String text = accListLink.getText();
        return text ;
    }
}
