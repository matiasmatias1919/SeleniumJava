package Cap_4.pages;

import Cap_4.helpers.Helpers;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import org.testng.Assert;

import java.time.Duration;

public class PageHome {

    private WebDriver driver;
    private WebDriverWait wait;
    private Helpers helpers;

    private By widgetsCard = By.xpath("//h5[text()='Widgets']");
    private By bookStoreCard = By.xpath("//h5[text()='Book Store Application']");


    public PageHome(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        this.helpers = new Helpers(driver);
    }


    public void clickWidgets() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));//CAP 6

        WebElement card = wait.until(ExpectedConditions.elementToBeClickable(widgetsCard));//ESTO TAMBIEN SALE EN CAP 6
        helpers.safeClick(card);
    }


    public void BookStoreApplication(){
        WebElement card = wait.until(ExpectedConditions.elementToBeClickable(bookStoreCard));
        helpers.safeClick(card);
    }

    public void pruebaAssert(){
        wait.until(ExpectedConditions.urlContains("books"));
        Assert.assertTrue(driver.getCurrentUrl().contains("books"), "No se navegó a Book Store Application");

    }
}