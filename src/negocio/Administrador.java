package negocio;

import excepciones.BrayanException;
import excepciones.NoPuedeSerAdminExcepcion;

public class Administrador extends Persona {
    public Administrador(String id, String nombre) throws BrayanException, NoPuedeSerAdminExcepcion {
        super(id, nombre);
    }
}
