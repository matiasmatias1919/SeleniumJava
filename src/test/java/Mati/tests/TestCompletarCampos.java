package Mati.tests;


import Mati.helpers.WebDriverManager;
import Mati.pages.PageHome;
import Mati.pages.PageLogin;
import Mati.pages.PageSelectMenu;//trae la clase PageSelectMenu
import Mati.pages.PageWidgets;
import org.testng.annotations.Test; //marca un método como test



public class TestCompletarCampos extends CondicionesComunes{


    @Test (priority = 1, description = "Login Incorrecto", enabled = true)
    public void loginPage(){
        WebDriverManager.setWindowSize(driver,"maximized");
        driver.switchTo().window(tabs.get(0));

        PageHome pageHome = new PageHome(driver);
        pageHome.clickWidgets();

        PageWidgets widgets = new PageWidgets(driver);
        widgets.openBooksAccordion();
        widgets.clickLogin();

        PageLogin paginaLogin = new PageLogin(driver);
        paginaLogin.login("user", "pass");
        paginaLogin.verifyFields();
    }


    @Test (priority = 2, description = "Seleccionar Group 1, option 2 de lista")
    public void flujoCompletoHastaSelectMenu() {
        //WebDriverManager.setWindowSize(driver,400,400);

        //switch tabs (clase 19)
        driver.switchTo().window(tabs.get(0));

        PageHome pageHome = new PageHome(driver);
        pageHome.clickWidgets();

        PageWidgets widgets = new PageWidgets(driver);
        widgets.openWidgetsAccordion();
        widgets.clickSelectMenu();

        PageSelectMenu pageSelectMenu = new PageSelectMenu(driver);
        pageSelectMenu.assertPageIsLoaded();
        pageSelectMenu.selectOption("Group 1, option 2");

    }


}

