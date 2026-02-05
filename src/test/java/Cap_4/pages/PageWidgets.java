package Cap_4.pages;

import Cap_4.helpers.Helpers;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;

public class PageWidgets {

    private WebDriver driver;
    private WebDriverWait wait;
    private Helpers helpers;

    private By widgetsAccordion = By.xpath("//div[@class='header-text' and text()='Widgets']");
    private By selectMenuOption = By.xpath("//span[text()='Select Menu']");
    private By booksAccordion = By.xpath("//*[@id=\"app\"]/div/div/div/div[1]/div/div/div[6]/span/div/div[1]");
    private By selectLoginOption = By.xpath("//span[text()='Login']");

    public PageWidgets(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        this.helpers = new Helpers(driver);
    }

    public void openBooksAccordion() {
        WebElement books = wait.until(ExpectedConditions.visibilityOfElementLocated(booksAccordion));
        helpers.safeClick(books);
    }

    public void clickLogin() {
        WebElement login = wait.until(ExpectedConditions.elementToBeClickable(selectLoginOption));//ESTO TAMBIEN SALE EN CAP 6
        helpers.safeClick(login);
    }

    public void openWidgetsAccordion() {
        WebElement widgets = wait.until(ExpectedConditions.visibilityOfElementLocated(widgetsAccordion));
        helpers.safeClick(widgets);
    }

    public void clickSelectMenu() {
        WebElement option = wait.until(ExpectedConditions.visibilityOfElementLocated(selectMenuOption));
        helpers.safeClick(option);
    }
}