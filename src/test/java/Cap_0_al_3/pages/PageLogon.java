package Cap_0_al_3.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class PageLogon {
    private WebDriver driver;
    private By titleText;
    public PageLogon(WebDriver driver){
        this.driver = driver;
        titleText = By.xpath("//*[@id=\"userForm\"]/div[1]/h2");

    }

    public void assertlogonPage(){
        //busca que algo sea verdadero
        Assert.assertTrue(driver.findElement(titleText).getText().contains("Welcome"));
    }
}
