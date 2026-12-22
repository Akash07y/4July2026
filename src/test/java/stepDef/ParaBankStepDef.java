package stepDef;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import pom.RegistrationPage;
import pom.ResultPage;
import pom.SelectedProductDetailsPage;

import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ParaBankStepDef {

    WebDriver driver ;
    String productName ;
    String productColor ;
    // Or
    String [] productDetils ;
    // Or
    HashMap<String, String> productDetailsCollection = new HashMap<String, String>();


    private RegistrationPage registrationPage ;
    private ResultPage resultPage ;
    private SelectedProductDetailsPage selectedProductDetailsPage ;
    private String prodyctrname ;

    @Given("I open the ParaBank application.")
    public void opneApplicationBeforeScenario(){
//        driver = new ChromeDriver();
//        driver.manage().window().maximize();
//        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//        driver.get("https://qa-parabank.parasoft.com/");
    }

    @Given("I login to the ParaBank application.")
    public void opneApplication(){

//        sendUserName("TestQAUser");
//        sendPassworrd("2545454");
    }

    //@And - can be use, but we prefred @Given @When @Then
    @Given("I click the Register link.")
    public void registerLink(){
        // POM Class name RegistrationPage
        registrationPage = new RegistrationPage(driver);
        registrationPage.clickOnRegistratiknLink();
    }

    @When("I Enter the customer's first name {string}")
    public void sendFirstName(String fName){
        registrationPage = new RegistrationPage(driver);
        registrationPage.enterCustomerFisrtName(fName);
    }

    @When("I enter the City {string} and State {string}")
    public void sendFirstName(String city, String state){
        registrationPage = new RegistrationPage(driver);
//        registrationPage.enterCity(city);
//        registrationPage.enterState(state);
    }

    // If we don't common method in POM class
    @When("I enter the customer details with :")
    public void enterCustomerInfo(DataTable dataTable){

        List<Map<String, String>> data = dataTable.asMaps(String.class, String.class);

        registrationPage = new RegistrationPage(driver);

        Map<String, String> fName = data.get(1);
        String name = fName.get("Fist Name");
        registrationPage.enterCustomerFisrtName(name);
        // OR
        registrationPage.enterCustomerFisrtName(data.get(1).get("Fist Name"));

//        registrationPage.enterCustomerLastName(data.get(2).get("Last Name"));
//        registrationPage.enterStreetAddress(data.get(3).get("Street Address"));
    }

    // If we have common method in POM class
    @When("I enter the customer details with : ")
    public void enterAllCustomerInfo(DataTable dataTable){
        List<Map<String, String>> data = dataTable.asMaps(String.class, String.class);
        registrationPage = new RegistrationPage(driver);
        registrationPage.enterAllCustomerInfo(data) ;
    }

    @Then("I verify and store the product details dosplyed on Result page")
    public void getData(){
        // // Approch 1
        resultPage = new ResultPage(this.driver);
        resultPage.verifySeachResuls();

        this.productName = resultPage.getProductName();
        this.productColor = resultPage.getProductColor();
        // OR
        this.productDetils[0] = resultPage.getProductName();
        this.productDetils[1] = resultPage.getProductColor();
        // OR
        this.productDetailsCollection.put("Product Name", resultPage.getProductName());
        this.productDetailsCollection.put("Product Color", resultPage.getProductColor());

        // Approch 2 - This step may not be required
        resultPage.getAndSaveProductDetails();
    }

    @Then("I verify product details on selected product page")
    public void verifyProductrDetils(){
        selectedProductDetailsPage = new SelectedProductDetailsPage(this.driver);

        // Approch 1
        selectedProductDetailsPage.verifyDetails(this.productName, this.productColor );
        // OR
        // Uisng Array
            // 1
        selectedProductDetailsPage.verifyDetails(this.productDetils[0], this.productDetils[1] );
            // 2
        selectedProductDetailsPage.verifyDetailsUsingArray(this.productDetils );

        // OR
             // 1
        selectedProductDetailsPage.verifyDetails(this.productDetailsCollection.get("Product Name"), this.productDetailsCollection.get("Product Color") );
            // 2
        selectedProductDetailsPage.verifyDetailsUsingCollection(this.productDetailsCollection);

        // Approch 2
        selectedProductDetailsPage.verifyDetails(ResultPage.name, ResultPage.color ) ;
             // OR
        selectedProductDetailsPage.verifyDetails();
    }
    @Then("I procced on Product details page with Add to card {string}")
    public  void test(String isAddToCard){

        selectedProductDetailsPage = new SelectedProductDetailsPage(this.driver);

        if(isAddToCard.equals("true"))
        {
//            selectedProductDetailsPage.clickOnAddToCartButton();
        }
        else
        {
//            selectedProductDetailsPage.clickOnBuyButton();
        }
    }

}







//1. Every Step Definition must be unique across the entire project.
//Duplicate steps should not exist in the same or different Step Definition classes.

//2. A step can be declared using any one of the annotations: @Given, @When, or @Then.
//3. Once declared, a step can be used with any Gherkin keyword: Given, When, Then, And, or But.
//4. The annotation used in the Step Definition does not restrict the Gherkin keyword used in
// the Feature File.
//Example: A step declared using @Given("I login to application")
// can be called using Given, When, or Then in the Feature File.

