package service.edd;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Setter
@Getter
@ToString
public class Lista {
    private String nombre;
    private Nodo ini;
    private Nodo fin;

    public Lista( String nombre ) {
        this.nombre = nombre;
    }

    public boolean estaVacia() {
        return ini == null;
    }

    public void insertarAlFrente( Object dato ) {
        Nodo nuevo = new Nodo( dato );
        if ( estaVacia() ) {
            ini = fin = nuevo;
        } else {
            nuevo.setSig( ini );
            ini = nuevo;
        }
    }
}