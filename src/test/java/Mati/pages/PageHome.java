package Mati.pages;

import Mati.helpers.Helpers;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import org.testng.Assert;

import java.time.Duration;

public class PageHome {

    private WebDriver driver;
    private WebDriverWait wait;

    private static By widgetsCard = By.xpath("//h5[text()='Widgets']");
    private By bookStoreCard = By.xpath("//h5[text()='Book Store Application']");


    public PageHome(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }


    public void clickWidgets() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));//CAP 6

        WebElement card = wait.until(ExpectedConditions.elementToBeClickable(widgetsCard));//ESTO TAMBIEN SALE EN CAP 6
        Helpers.safeClick(card,driver);
    }


    public void BookStoreApplication(){
        WebElement card = wait.until(ExpectedConditions.elementToBeClickable(bookStoreCard));
        Helpers.safeClick(card,driver);
    }

    public void pruebaAssert(){
        wait.until(ExpectedConditions.urlContains("books"));
        Assert.assertTrue(driver.getCurrentUrl().contains("books"), "No se navegó a Book Store Application");

    }
    public void getTitle(){
        String title= driver.getTitle();
        Assert.assertEquals(title, "DEMOQA");

        //Forma de corroborar la existencia de elementos
        Assert.assertTrue(driver.findElements(By.name("title")).size()!=0,"El titulo no existe");


    }
}