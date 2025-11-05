package negocio;

import excepciones.BrayanException;
import excepciones.NoPuedeSerAdminExcepcion;

public abstract class Persona {
    private String id;
    private String nombre;

    public Persona(String id, String nombre) throws BrayanException, NoPuedeSerAdminExcepcion {
        if (nombre.equals("Brayan")||nombre.equals("Bryan")) {
            throw new BrayanException("A esta persona no se le puede vender ");
        }
        if (nombre.equals("Daniela")||nombre.equals("Valeria")||nombre.equals("Valentina")||nombre.equals("Isaac")) {
            throw new NoPuedeSerAdminExcepcion("Esta persona no puede ser administrador");
        }
        this.id = id;
        this.nombre = nombre;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public String toString() {
        return "Persona{" +
                "id='" + id + '\'' +
                ", nombre='" + nombre + '\'' +
                '}';
    }
}
