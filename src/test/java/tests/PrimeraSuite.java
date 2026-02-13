package tests;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;

public class PrimeraSuite {
    @BeforeSuite
    public void antesDeLaSuite(){
        System.out.println("------------------------");
        System.out.println("Preparando los datos para la suite");
        System.out.println("Preparando datos...");
        System.out.println("Preparando esquema...");
        System.out.println("Preparando ambiente...");
        System.out.println("------------------------");
    }
    @AfterSuite
    public void despuesDeLaSuite(){
        System.out.println("------------------------");
        System.out.println("Eliminando los datos para la suite");
        System.out.println("Eliminando datos...");
        System.out.println("Eliminando esquema...");
        System.out.println("Eliminando ambiente...");
        System.out.println("------------------------");
    }
}
