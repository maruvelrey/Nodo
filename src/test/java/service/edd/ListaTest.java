package service.edd;

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

public class ListaTest {

    private Lista lista;

    @Before
    public void before() {
        lista = new Lista( "Lista");
    }

    @Test
    public void testEstaVacia() {
        assertEquals(true, lista.estaVacia() );
    }

    @Test
    public void testEstaVaciaConElementos() {
        lista.insertarAlFrente("dato");
        assertEquals( false, lista.estaVacia() );
    }
}