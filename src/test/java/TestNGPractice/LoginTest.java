package TestNGPractice;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginTest {
     public static void main(String[] args){
         WebDriver driver = new ChromeDriver();
         LoginPage pg = new LoginPage(driver);
         driver.get("https://www.saucedemo.com/");

//         pg.enterUsername("standard_user");
//         pg.enterPassword("secret_sauce");
//         pg.clickLogin();

         pg.login("standard_user","secret_sauce");
     }
}
