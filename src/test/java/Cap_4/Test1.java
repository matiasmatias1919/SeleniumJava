package Cap_4;


import Cap_4.helpers.Helpers;
import Cap_4.helpers.WebDriverManager;
import Cap_4.pages.PageHome;
import Cap_4.pages.PageLogin;
import Cap_4.pages.PageSelectMenu;//trae la clase PageSelectMenu
import Cap_4.pages.PageWidgets;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver; //la implementacion concreta (chrome)
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;//testNG se ejecuta después de cada test
import org.testng.annotations.BeforeMethod;//se ejecuta antes de cada test
import org.testng.annotations.Test; //marca un método como test
import java.time.Duration;
import java.util.ArrayList;


public class Test1 {

    private WebDriver driver;//variable que guarda el navegador (Chrome)
    ArrayList<String> tabs;


    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();//abre una ventana nueva de Chrome
        driver.manage().window().maximize();//Hace que el navegador esté en pantalla completa.

        //modificar tamaño del navegador (Clase 17)
        /*driver.manage().window().setSize(new Dimension(800,800));
        for (int i=0; i<=600;i+=5)
            driver.manage().window().setPosition(new Point(i,i));*/

        driver.get("https://demoqa.com");//va a esta URL

        //switch tabs (clase 19)
        JavascriptExecutor javascriptExecutor = (JavascriptExecutor) driver;
        String googleWindow = "window.open('https://google.com')";
        javascriptExecutor.executeScript(googleWindow);
        tabs = new ArrayList<String>(driver.getWindowHandles());
    }

    @Test//(clase 13)
    public void loginPage(){
        WebDriverManager.setWindowSize(driver,"maximized");
        driver.switchTo().window(tabs.get(0));

        PageHome home = new PageHome(driver);
        home.clickWidgets();

        PageWidgets widgets = new PageWidgets(driver);
        widgets.openBooksAccordion();
        widgets.clickLogin();

        PageLogin paginaLogin = new PageLogin(driver);
        paginaLogin.login("user", "pass");
        paginaLogin.verifyFields();
    }

    @Test(priority = 1)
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

    @Test(priority = 2)
    public void flujoCompletoHastaSelectMenu() {
        WebDriverManager.setWindowSize(driver,400,400);

        //switch tabs (clase 19)
        driver.switchTo().window(tabs.get(0));

        PageHome home = new PageHome(driver);
        home.clickWidgets();

        PageWidgets widgets = new PageWidgets(driver);
        widgets.openWidgetsAccordion();
        widgets.clickSelectMenu();


        PageSelectMenu pageSelectMenu = new PageSelectMenu(driver);
        pageSelectMenu.assertPageIsLoaded();
        pageSelectMenu.selectOption("Group 1, option 2");

    }

    @AfterMethod
    public void tearDown(ITestResult result) {
        if (!result.isSuccess()) {
            Helpers.takeScreenshot("Error",driver);
        }
        driver.quit();
    }
}

