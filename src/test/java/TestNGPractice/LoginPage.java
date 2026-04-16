package TestNGPractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {

    WebDriver driver;

    LoginPage(WebDriver d){
        driver=d;
        PageFactory.initElements(driver, d);
    }

    // Without using PageFactory
//    By username = By.id("user-name");
//    By password = By.id("password");
//    By loginBtn = By.id("login-button");
//
//    public void enterUsername(String uname){
//        driver.findElement(username).sendKeys(uname);
//    }
//    public void enterPassword(String pwd){
//        driver.findElement(password).sendKeys(pwd);
//    }
//    public void clickLogin(){
//        driver.findElement(loginBtn).click();
//    }

    @FindBy(id = "user-name")
    WebElement username;

    @FindBy(id = "password")
    WebElement password;

    @FindBy(id = "login-button")
    WebElement loginBtn;


    public void login(String u, String p){
        username.sendKeys(u);
        password.sendKeys(p);
        loginBtn.click();
    }

}
