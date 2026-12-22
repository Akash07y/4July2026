package test;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

public class Selenium_19 {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://tree.taiga.io/project/ajaykumar111-first1/timeline");
        Thread.sleep(5000);

        // How to Handle the ShadowRoot
        // Selenium 4.x.x - Using getShadowRoot()
        // Find the Shadow Host Element
        WebElement shadowHost  = driver.findElement(By.xpath("//div[@ng-if='vm.project']//tg-legacy-loader"));

        // getShadowRoot()  is introduced in Selenium 4.0.0
        // Get the Shadow root from Shadow Host
        SearchContext shadowRoot = shadowHost.getShadowRoot();

        // Find the element inside Shadow root
        WebElement issueLink = shadowRoot.findElement(By.cssSelector("a[title='Issues']"));

        String value = issueLink.getAttribute("href");
        System.out.println(value);
        issueLink.click();


        // In Selenium 3.X.X - Using JavascriptExecutor
        WebElement shadowHost_2  = driver.findElement(By.xpath("//div[@ng-if='vm.project']//tg-legacy-loader"));

        JavascriptExecutor js = (JavascriptExecutor) driver;
        WebElement issueLink_2 = (WebElement) js.executeScript("return arguments[0].shadowRoot.querySelector('a[title='Issues']')", shadowHost_2);

        issueLink_2.click();

        // How to Handle the Nested ShadowRoot

        // Grand Parent ShdowRoot - Main root, host find from driver.findElement
        WebElement shadowHost_One = driver.findElement(By.xpath("//ntp-app"));  // Find Host
        SearchContext shadowRoot_1 = shadowHost_One.getShadowRoot();  // get shadow root

        // Parent ShdowRoot - Inside shadowroot 1, host find from shadowroot_1 i.e. from SearchContext.findElement,
        WebElement shadowHost_two = shadowRoot_1.findElement(By.cssSelector("ntp-searchbox[id='searchbox']"));   // Find Host
        SearchContext shadowRoot_2 = shadowHost_two.getShadowRoot();   // get shadow root

        // Child ShdowRoot  - Inside shadowroot 2, host find from shadowroot_2 i.e. from SearchContext.findElement,
        WebElement shadowHost_Three = shadowRoot_2.findElement(By.cssSelector("cr-searchbox-input[id='input']"));  // Find Host
        SearchContext shadowRoot_3  = shadowHost_Three.getShadowRoot();   // get shadow root

        // Target WebElement - Inside shadowroot 3, elemnt find from shadowroot_3 i.e. from SearchContext.findElement,
        WebElement search =  shadowRoot_3.findElement(By.xpath("textarea[id='input']"));  // Find Element
        search.sendKeys("Automation");
    }
}
