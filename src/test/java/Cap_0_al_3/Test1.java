package Cap_0_al_3;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import Cap_0_al_3.pages.PageLogin;
import Cap_0_al_3.pages.PageLogon;
import Cap_0_al_3.pages.PageReservation;

public class Test1 {
        private WebDriver driver;

        @BeforeMethod
        public void setUp(){
            driver = new ChromeDriver();
            driver.manage().window().maximize();
            driver.navigate().to("https://demoqa.com/login");

        }

        @Test
        public void pruebaUno(){
            PageLogin pageLogin = new PageLogin(driver);
            PageLogon pageLogon = new PageLogon(driver);
            pageLogin.login("user","user");
            pageLogon.assertlogonPage();

        }

        @Test
        public void pruebaDos(){
            PageLogin pageLogin = new PageLogin(driver);
            PageReservation pageReservation = new PageReservation(driver);
            pageLogin.login("admin","admin");
            pageReservation.assertPage();

    }


        @AfterMethod
        public void tearDown(){
            driver.quit();
        }


}
