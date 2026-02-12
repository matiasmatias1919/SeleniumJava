package Mati.helpers;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;

import java.io.File;
import java.io.IOException;

public class Helpers {

    private WebDriver driver;

    public Helpers(WebDriver driver) {
        this.driver = driver;
    }


    public void sleepSeconds(int seconds){
        try{
            Thread.sleep(seconds*1000);
        }catch (InterruptedException e){
            // Todo Auto-generated catch block
            e.printStackTrace();
        }

    }

    // =========================
    // CLICK SEGURO
    // =========================
    public static void safeClick(WebElement element,WebDriver driver) {
        try {
            scrollToCenter(element,driver);
            element.click();
        } catch (ElementClickInterceptedException e) {
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].click();", element);
        }
    }

    // =========================
    // SCROLL CENTRADO
    // =========================
    public static void scrollToCenter(WebElement element,WebDriver driver) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript(
                "arguments[0].scrollIntoView({block:'center'});",
                element);
    }

    // =========================
    // ELIMINAR ADS / OVERLAYS
    // =========================

    //Esto no lo estoy usando
//    public void removeOverlays() {
//        JavascriptExecutor js = (JavascriptExecutor) driver;
//        js.executeScript(
//                """
//                document.querySelectorAll(
//                    "iframe, img[alt='Advertisement'], div[style*='position: fixed'], div[class*='overlay'], div[class*='ad']"
//                ).forEach(e => e.remove());
//                """
//        );
//    }

    public static void takeScreenshot(String screenName, WebDriver driver){
        File myScreenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        try {
            FileUtils.copyFile(myScreenshot, new File(screenName+"_"+System.currentTimeMillis() + ".png"));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}
