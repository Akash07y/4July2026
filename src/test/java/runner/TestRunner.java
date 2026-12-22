package runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;


@CucumberOptions (

       features = "src/test/java/feature",
       glue = {"stepDef", "hooks"} ,
       plugin = {
               "pretty",
                "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm"
       }
    //   tags = "@sanity"
)

public class TestRunner extends AbstractTestNGCucumberTests {

}

