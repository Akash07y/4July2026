package test;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.util.List;

public class Selenium_17 {

    public static void main(String[] args) throws IOException, InterruptedException, MalformedURLException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://www.amazon.in/");
        Thread.sleep(5000);

        // How to validate broken Links
        System.out.println("Test");
        List<WebElement> links = driver.findElements(By.tagName("a"));

        System.out.println(links.size());
        for(WebElement link : links)
        {
            String hrefValue = link.getAttribute("href") ;
            if(hrefValue != null &&  !hrefValue.isBlank() && !hrefValue.isEmpty())
            {
                // URL validate
                // URL url = new URL(hrefValue);   // Constructor Deprecated, so used below code
                URL u = new URL("") ;
                URL url = URI.create(hrefValue).toURL() ;
                HttpURLConnection connection = (HttpURLConnection)url.openConnection() ;
                connection.setRequestMethod("HEAD");
                connection.setConnectTimeout(5000);
                connection.connect();  // URL hit/ open
                int statusCode = connection.getResponseCode();

                if(statusCode >= 400)
                {
                    System.out.println("Broken Link " + hrefValue );
                }
                else
                {
                    System.out.println("Valid link " + hrefValue );
                }
                connection.disconnect();
            }
            else
            {
                System.out.println("Link not found");
            }
        }

        // How to validate broken Images
        List<WebElement> images = driver.findElements(By.tagName("img"));

        for(WebElement image : images)
        {
            String srcValue = image.getAttribute("src");
            if(srcValue != null && !srcValue.isEmpty() && !srcValue.isBlank())
            {
                JavascriptExecutor js = (JavascriptExecutor) driver ;
                boolean isLoaded = (Boolean) js.executeScript( "return arguments[0].complete && " + "arguments[0].naturalWidth>0 ; ", image );

                if(isLoaded == true)
                {
                    System.out.println("Valid Image");
                }
                else
                {
                    System.out.println("Invalid Image");
                }
            }
        }
    }
}
