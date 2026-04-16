package TestNGPractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.*;

import java.time.Duration;

public class LoginDataDrivenTest {

    WebDriver driver;
    WebDriverWait wait;

    @BeforeClass
    public void setup() {
        // Initialize Driver
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        // Set wait to 10s to be safe with network latency
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @BeforeMethod
    public void openLoginPage() {
        driver.get("https://the-internet.herokuapp.com/login");
    }

    @DataProvider(name = "loginData")
    public Object[][] loginData() {
        return new Object[][]{
                {"tomsmith", "SuperSecretPassword!"} // Valid Case
//                {"wrongUser", "wrongPass"}             // Invalid Case
        };
    }

    @Test(dataProvider = "loginData")
    public void loginTest(String username, String password) {
        // 1. Locate elements and perform login
        driver.findElement(By.id("username")).sendKeys(username);
        driver.findElement(By.id("password")).sendKeys(password);
        driver.findElement(By.cssSelector("button[type='submit']")).click();

        // 2. Wait for the Flash Message (ID "flash" is common to both outcomes)
        WebElement flashMessage = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("flash"))
        );

        String message = flashMessage.getText();

        // 3. Conditional Assertions based on the input data
        if (username.equals("tomsmith")) {
            // Validation for Successful Login
            Assert.assertTrue(message.contains("You logged into a secure area!"),
                    "Expected success message but found: " + message);

            // Verify Logout button exists ONLY for successful login
            boolean isLogoutPresent = driver.findElements(By.xpath("//a[contains(@class,'button')]//i[contains(text(),'Logout')]")).size() > 0;
            Assert.assertTrue(isLogoutPresent, "Logout button should be visible after successful login.");
        } else {
            // Validation for Failed Login
            Assert.assertTrue(message.contains("Your username is invalid!"),
                    "Expected invalid credentials message but found: " + message);
        }
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}