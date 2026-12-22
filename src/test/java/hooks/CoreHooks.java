package hooks;

import driverSetup.DriverFactory;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.WebDriver;
import utility.ScreenshotUtility;

import java.io.IOException;

public class CoreHooks extends DriverFactory {

    // if driver in DriverFactory is private
    private WebDriver driver ;

    @Before
    public void beforeScenario(Scenario scenario) throws InterruptedException {

        // Initialize the browser
        setup();

        this.driver = getDriver(); // if driver in DriverFactory is private
        System.out.println("Browser launch for Scenario : " + scenario.getName());
    }

    @After
    public void afterScenario(Scenario scenario) throws IOException {

        // isFailed => TRUE - if Scenario is Failed  |  FALSE - if Scenario is Passed
        if( scenario.isFailed() ) {
            System.out.println("Scenario Failed : " + scenario.getName());
            ScreenshotUtility.captureScreenshot(driver, scenario.getName());
        }

        tearDown() ; // Browser closed
        System.out.println("Browser closed after Scenario : " + scenario.getName());
    }
}
