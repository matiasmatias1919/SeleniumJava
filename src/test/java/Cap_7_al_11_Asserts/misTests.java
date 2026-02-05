package Cap_7_al_11_Asserts;

import org.testng.Assert;
import org.testng.annotations.Test;

public class misTests {

    private int numeroUno = 5;
    private int numeroDos = 3;

    @Test
    public void testNumeroVerdadero(){
        Assert.assertTrue(numeroUno == numeroDos+2, "El nro. no es verdadero "+String.valueOf(numeroUno));
    }

    @Test
    public void TestNumeroFalso(){
        Assert.assertFalse(numeroUno==numeroDos, "Ambos nros. no son iguales");
    }

    @Test
    public void testNumerosIguales(){
        Assert.assertEquals(numeroUno+10, numeroDos+12);
    }

    @Test
    public void testNumerosNoIguales(){
        Assert.assertNotEquals(numeroUno-1, numeroDos*514);
    }

    @Test
    public void testDeNoNulo(){
        Personas persona = new Personas("Pepe", "Gonzalez");
        Assert.assertNotNull(persona);
    }

    @Test
    public void testDeNulo(){
        Personas persona = null;
        Assert.assertNull(persona);
    }

    @Test
    public void noMismoObjeto(){
        Personas persona = new Personas("Pepe", "Gonzalez");
        Personas personaDos = new Personas("Pepe", "Gonzalez");
        Assert.assertNotSame(persona, personaDos);
    }

    @Test
    public void mismoObjeto(){
        Personas persona = new Personas("Pepe", "Gonzalez");
        Personas personaDos = persona;
        Assert.assertSame(persona, personaDos);
    }

}
