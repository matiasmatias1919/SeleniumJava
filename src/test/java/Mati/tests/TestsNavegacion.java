package Mati.tests;

import Mati.helpers.WebDriverManager;
import Mati.pages.PageHome;
import org.testng.annotations.Test;

import java.time.Duration;

public class TestsNavegacion extends CondicionesComunes{

    @Test(description = "Navegar hasta bookstore")
    public void homePage(){

        //switch tabs (clase 19)
        driver.switchTo().window(tabs.get(1));
        driver.navigate().to("https://youtube.com");
        driver.switchTo().window(tabs.get(0));

        WebDriverManager.setWindowSize(driver,"fullscreen");

        PageHome pageHome = new PageHome(driver);
        pageHome.BookStoreApplication();
        pageHome.pruebaAssert();

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10)); //CAP 5
    }

    @Test (description = "Assert fallido en homepage")
    public void pruebaTituloPagina(){
        driver.switchTo().window(tabs.get(0));
        PageHome home = new PageHome(driver);
        home.getTitle();
    }
}
