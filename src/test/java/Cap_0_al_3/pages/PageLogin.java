package Cap_0_al_3.pages;

import Cap_0_al_3.helpers.Helpers;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class PageLogin {
    private WebDriver driver;
    private By userField;
    private By passwordField;
    private By loginButton;

    public PageLogin(WebDriver driver){
        this.driver = driver;
        userField = By.id("userName");
        passwordField = By.id("password");
        loginButton = By.id("login");
    }

    public void login(String user, String pass){
        driver.findElement(userField).sendKeys(user);
        driver.findElement(passwordField).sendKeys(pass);
        driver.findElement(loginButton).click();
        Helpers helper = new Helpers();
        helper.sleepSeconds(4);
    }

}
