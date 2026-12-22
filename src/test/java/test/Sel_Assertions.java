package test;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import javax.swing.*;

public class Sel_Assertions {

    @Test
    void test(){
        String actualURL = "https://amezon.com";
        String expectedURL = "https://amezon.com";

        // assertEquals    ==
        // 1. Compare => actual and expected => is Equals =>Result = boolean
        // 2. Decision => Based on Boolean results => TRUE - PASSED  or FALSE  - FAILED
        // 3. Result Apply/stotre => TRUE - PASSED  or FALSE  - FAILED

        // If actual is EQUALS to expected => Assertion/verification is PASSED
        // If actual is NOT EQUALS to expected => Assertion/verification is FAILED
        Assert.assertEquals(actualURL, expectedURL);

        // assertNotEquals   !=
        // 1. Compare => actual and expected => => is Not Equals => Result = boolean
        // 2. Decision => Based on Boolean results => TRUE - PASSED  or FALSE  - FAILED
        // 3. Result Apply/stotre => TRUE - PASSED  or FALSE  - FAILED

        // If actual is NOT EQUALS to expected => Assertion/verification is PASSED
        // If actual is EQUALS to expected => Assertion/verification is FAILED
        Assert.assertNotEquals(actualURL, expectedURL);


        boolean result = actualURL.equals(expectedURL) ;

        // 2. Decision => Based on Boolean results => TRUE - PASSED  or FALSE  - FAILED
        // 3. Result Apply/stotre => TRUE - PASSED  or FALSE  - FAILED
        Assert.assertTrue(result); // Argument data = True = PASSED
        // Argument data = True = Failed

        // 2. Decision => Based on Boolean results => TRUE - PASSED  or FALSE  - FAILED
        // 3. Result Apply/stotre => TRUE - PASSED  or FALSE  - FAILED
        Assert.assertFalse(result); // Argument data = False = PASSED
                              // Argument data = True = Failed

        boolean result_2 = actualURL.equals(expectedURL) ;

        if (result_2)
        {
            System.out.println("Passed");
        }
        else
        {
            Assert.fail();
        }

        // No Compare, No Decision
        Assert.fail(); // It will fail the test method
                       // By default every test method is Passed

        System.out.println("======================");

//        SoftAssert softAssert = new SoftAssert();
//        softAssert.assertEquals();
//        softAssert.assertNotEquals();
//        softAssert.assertTrue();
//        softAssert.assertFalse();
//        softAssert.fail();
//        softAssert.assertAll(); // Apply the results of Soft Assert on the test method
    }
}
