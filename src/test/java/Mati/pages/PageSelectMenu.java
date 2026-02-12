package Mati.pages;

//demoQA usa React: hay elementos que no existen siempre, aparecen solo despues de una accion
//Las opciones del menu no están en la pagina al cargar.

import Mati.helpers.Helpers;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;//qué condición esperamos
import org.openqa.selenium.support.ui.WebDriverWait;//espera sin usar el sleep
import org.testng.Assert;//verificar algo (test)
import java.time.Duration;
import java.util.List;//una lista de elementos

public class PageSelectMenu {

    private WebDriver driver;
    private WebDriverWait wait;
    private Helpers helpers;

    private By titleText = By.xpath("//*[@id='selectMenuContainer']/h1");
    private By selectDropdown = By.id("withOptGroup");
    private By options = By.cssSelector("div[class*='option']");
    private By selectedValue = By.cssSelector("div[class*='singleValue']");

    public PageSelectMenu(WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        this.helpers = new Helpers(driver);
    }

    public void assertPageIsLoaded(){
        //helpers.removeOverlays();
        String title = wait.until(
                ExpectedConditions.visibilityOfElementLocated(titleText)).getText();
        Assert.assertEquals(title, "Select Menu");
    }

    public void selectOption(String optionText){
        //helpers.removeOverlays();
        WebElement dropdown = wait.until(
                ExpectedConditions.elementToBeClickable(selectDropdown));
        Helpers.safeClick(dropdown,driver);

        List<WebElement> optionList = wait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(options));

        for (WebElement option : optionList) {
            if (option.getText().equals(optionText)) {
                Helpers.safeClick(option,driver);
                break;
            }
        }
        //confirmar opción seleccionada correctamente
        String title = wait.until(
                ExpectedConditions.visibilityOfElementLocated(selectedValue)).getText();
        Assert.assertEquals(title, optionText);
    }
}

