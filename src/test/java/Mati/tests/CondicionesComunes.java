package Mati.tests;

import Mati.helpers.Helpers;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.util.ArrayList;

public class CondicionesComunes {

    protected WebDriver driver;//variable que guarda el navegador (Chrome)
    ArrayList<String> tabs;

    @BeforeMethod
    public void setUp() {

        //headless ChromeOptios-----
        ChromeOptions chromeOptions = new ChromeOptions();
        chromeOptions.addArguments("--headless");
        //driver = new ChromeDriver(chromeOptions);//abre una ventana nueva de Chrome


        //abrir chrome en Windows 10, y firefox en otros Sistemas operativos
        System.out.println(System.getProperty("os.name"));
        if (System.getProperty("os.name").equals("Windows 10")){
            driver = new ChromeDriver(chromeOptions);
        }else {
            driver = new FirefoxDriver();
        }

        driver.get("https://demoqa.com");//va a esta URL

        //switch tabs (clase 19)
        JavascriptExecutor javascriptExecutor = (JavascriptExecutor) driver;
        String googleWindow = "window.open('https://google.com')";
        javascriptExecutor.executeScript(googleWindow);
        tabs = new ArrayList<String>(driver.getWindowHandles());
    }


    @AfterMethod
    public void tearDown(ITestResult result) {
        System.out.println("El test "+result.getMethod().getDescription()+" resulto: "+result.getStatus());
        if (!result.isSuccess()) {
            Helpers.takeScreenshot("Error",driver);
        }
        driver.quit();
    }
}
