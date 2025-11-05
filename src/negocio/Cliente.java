package negocio;

import excepciones.BrayanException;
import excepciones.NoPuedeSerAdminExcepcion;

public class Cliente extends Persona {
    private float montoCompra;

    public Cliente(String id, String nombre, float montoCompra) throws BrayanException, NoPuedeSerAdminExcepcion {
        super(id, nombre);
        this.montoCompra = montoCompra;
    }

    public float getMontoCompra() {
        return montoCompra;
    }

    public void setMontoCompra(float montoCompra) {
        this.montoCompra = montoCompra;
    }

    @Override
    public String toString() {
        return "Cliente{" +
                "montoCompra=" + montoCompra +
                '}';
    }
}
