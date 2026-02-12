package Mati.helpers;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;

public class WebDriverManager {
    public static void setWindowSize(WebDriver driver, String size){
        if (size.toLowerCase()=="maximized"){
            driver.manage().window().maximize();
        }
        if (size.toLowerCase()=="fullscreen"){
            driver.manage().window().fullscreen();
        }
    }
    public static void setWindowSize(WebDriver driver, int x, int y){
            driver.manage().window().setSize(new Dimension(x,y));
    }

    //modificar tamaño del navegador (Clase 17)
        /*driver.manage().window().setSize(new Dimension(800,800));
        for (int i=0; i<=600;i+=5)
            driver.manage().window().setPosition(new Point(i,i));*/
}
