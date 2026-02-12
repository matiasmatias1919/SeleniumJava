package Mati.pages;

import Mati.helpers.Helpers;
import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;
import java.util.List;

public class PageLogin {
    private WebDriver driver;
    private WebDriverWait wait;
    private Helpers helpers;

    //Page Factory Verbose way
    @FindBy(how = How.ID,using = "userName")
    private WebElement userFieldElement;
    //private By userField;

    //Page Factory Simplificado
    @FindBy(id = "password")
    private WebElement passwordFieldElement;
    //private By passwordField;

    private By loginButton;
    @FindBy(how = How.TAG_NAME,using = "input")
    private List<WebElement> fields;
    //private By fields;


    public PageLogin(WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        //userField = By.id("userName");
        //passwordField = By.id("password");
        loginButton = By.id("login");
        //fields = By.tagName("input");
        this.helpers = new Helpers(driver);
        PageFactory.initElements(driver,this);
    }

    public void login(String user, String pass){
        //driver.findElement(userField).sendKeys(user);
        userFieldElement.sendKeys(user);
        //driver.findElement(passwordField).sendKeys(pass);
        passwordFieldElement.sendKeys(pass);
        WebElement login = wait.until(ExpectedConditions.elementToBeClickable(loginButton));
        helpers.safeClick(login,driver);

//        File myScreenshot = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
//        try{
//            FileUtils.copyFile(myScreenshot, new File("LOGIN "+System.currentTimeMillis()+".png"));
//        }catch (IOException e){
//            e.printStackTrace();
//        }

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }




    public void verifyFields(){
        //List<WebElement> loginFields = driver.findElements(fields);
        Assert.assertTrue(fields.size()==2);
    }

}
