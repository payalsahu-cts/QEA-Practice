package TestNGPractice;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.testng.Assert;
import org.testng.annotations.*;

public class CrossBrowsingTestingDemo {

    WebDriver driver;

    @BeforeMethod
    @Parameters("browser")
    public void setup(String browser){
        browser=browser.toLowerCase();
        switch (browser){
            case "chrome":
                driver = new ChromeDriver();
                break;
            case "msedge" :
                driver = new EdgeDriver();
                break;
            case "firefox" :
                driver = new FirefoxDriver();
                break;
            case "safari" :
                driver = new SafariDriver();
                break;
            default:
                driver=null;
                break;
        }


    }

    @Test
    public void verifyTitle(){
        driver.get("https://www.google.com/");
        String actual = "Google";
        String expected = driver.getTitle();

        Assert.assertEquals(actual, expected);
    }

    @AfterMethod
    public  void tearDown(){
        driver.quit();
    }
}
