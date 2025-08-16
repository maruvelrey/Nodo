package service.edd;

import org.junit.Test;
import static org.junit.Assert.*;

public class NodoTest {

    @Test
    public void testCrearN() {
        Nodo nodo = new Nodo( "dato" );
        assertEquals("dato", nodo.getDato() );
    }

    @Test
    public void testEnlazarN() {
        Nodo n1 = new Nodo("primero");
        Nodo n2 = new Nodo("segundo");
        n1.setSig( n2 );
        assertEquals( n2, n1.getSig() );
    }

}