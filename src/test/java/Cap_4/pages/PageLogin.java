package Cap_4.pages;

import Cap_4.helpers.Helpers;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.List;

public class PageLogin {
    private WebDriver driver;
    private WebDriverWait wait;
    private Helpers helpers;
    private By userField;
    private By passwordField;
    private By loginButton;
    private By fields;


    public PageLogin(WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        userField = By.id("userName");
        passwordField = By.id("password");
        loginButton = By.id("login");
        fields = By.tagName("input");
        this.helpers = new Helpers(driver);
    }

    public void login(String user, String pass){
        driver.findElement(userField).sendKeys(user);
        driver.findElement(passwordField).sendKeys(pass);
        WebElement login = wait.until(ExpectedConditions.elementToBeClickable(loginButton));
        helpers.safeClick(login);

        File myScreenshot = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
        try{
            FileUtils.copyFile(myScreenshot, new File("LOGIN "+System.currentTimeMillis()+".png"));
        }catch (IOException e){
            e.printStackTrace();
        }

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }




    public void verifyFields(){
        List<WebElement> loginFields = driver.findElements(fields);
        System.out.println(loginFields.size());
        Assert.assertTrue(loginFields.size()==2);
    }

}
