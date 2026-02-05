package Cap_0_al_3.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class PageReservation {
    public WebDriver driver;
    private By titleText;
    public PageReservation(WebDriver driver){
        this.driver = driver;
        titleText = By.xpath("//*[@id=\"userForm\"]/div[1]/h2");
    }

    public void assertPage(){
        Assert.assertTrue(driver.findElement(titleText).getText().contains("Welcome"));
    }
}
