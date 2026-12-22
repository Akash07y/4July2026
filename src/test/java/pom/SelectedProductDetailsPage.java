package pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import java.util.HashMap;

public class SelectedProductDetailsPage {

    @FindBy(xpath = "locator for product name on product details pahe")
    private WebElement selectedProductName ;

    @FindBy(xpath = "locator for product name on product details pahe")
    private WebElement selectedProductColor ;

    private WebDriver driver;

    public SelectedProductDetailsPage(WebDriver driver) {
        this.driver = driver ;
        PageFactory.initElements(driver, this);
    }

    public String getSelectedProductName(){
        try{
            String text =  selectedProductName.getText();
            return text;
        }
        catch (Exception e)
        {

        }
        return "";
    }


    // Approch 1 and 2 - with varibales
    public void verifyDetails(String productName, String productColor){
        try
        {
            Assert.assertEquals(selectedProductName.getText(), productName );
            Assert.assertEquals(selectedProductColor.getText(), productColor );
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    // Approch 1 - with arry
    public void verifyDetailsUsingArray(String [] productDetails){
        try
        {
            Assert.assertEquals(selectedProductName.getText(), productDetails[0] );
            Assert.assertEquals(selectedProductColor.getText(), productDetails[1] );
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    // Approch 1 - with collection
    public void verifyDetailsUsingCollection(HashMap<String, String> productDetails ){
        try
        {
            Assert.assertEquals(selectedProductName.getText(), productDetails.get("Product Name") );
            Assert.assertEquals(selectedProductColor.getText(), productDetails.get("Product Color")  );
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    // Approch 2
    public void verifyDetails(){
        try
        {
            Assert.assertEquals(selectedProductName.getText(), ResultPage.name );
            Assert.assertEquals(selectedProductColor.getText(), ResultPage.color );
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
