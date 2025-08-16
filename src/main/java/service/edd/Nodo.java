package service.edd;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class Nodo {
    private Object dato;
    private Nodo sig;

    public Nodo( Object dato ) {
        this.dato = dato;
        this.sig = null;
    }
}