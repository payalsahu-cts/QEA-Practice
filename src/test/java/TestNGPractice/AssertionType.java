package TestNGPractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;

public class AssertionType {

    @Test
    public void verifyTitle(){
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.google.com/");

        //Hard Assertions
        String expected = "Google";
        String actual = driver.getTitle();

        Assert.assertEquals(actual, expected);
        System.out.println("Hard Assertion");

        //Soft Assertions
//        SoftAssert soft = new SoftAssert();
//        WebElement logo = driver.findElement(By.className("lnXdpd"));
//        soft.assertTrue(logo.isDisplayed());
//        soft.assertEquals(actual, expected);
//        System.out.println("continue execution");
//
//        soft.assertAll();
        driver.quit();

    }
}
