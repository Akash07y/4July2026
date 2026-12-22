package pom;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;
import java.util.Map;

public class RegistrationPage {

    @FindBy(xpath="")
    private WebElement registerLink ;

    @FindBy(xpath="")
    private WebElement customerFisrtName ;

    public RegistrationPage(WebDriver driver)
    {
        PageFactory.initElements(driver, this);
    }

    public void clickOnRegistratiknLink(){
        registerLink.click();
    }

    public void enterCustomerFisrtName(String name){
        customerFisrtName.sendKeys(name);
    }

    public void enterAllCustomerInfo(List<Map<String, String>> data){
        this.enterCustomerFisrtName(data.get(1).get("Fist Name"));
//        this.enterCustomerLastName(data.get(2).get("Last Name"));
//        this.enterStreetAddress(data.get(3).get("Street Address"));
    }
}
