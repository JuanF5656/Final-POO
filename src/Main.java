import excepciones.BrayanException;
import excepciones.NoPuedeSerAdminExcepcion;
import negocio.Administrador;
import negocio.Cliente;
import negocio.Persona;
import java.util.Scanner;

import java.util.ArrayList;

public class Main {
    static void mostrarMenu(){
        System.out.println("------Seleccione una opción-----");
        System.out.println("1. Insertar Administrador");
        System.out.println("2. Insertar Cliente");
        System.out.println("3. Mostrar Cliente con monto de compra más grande");
        System.out.println("4. Mostrar promedio de compra de todos los clientes");
        System.out.println("5. Salir");
    }
    public static void compararMontos(ArrayList<Cliente> clientes){
        float max = 0;
        String maxcliente = " ";
        for (int i = 0; i<clientes.size(); i++){
            if (clientes.get(i).getMontoCompra()> max){
                max = clientes.get(i).getMontoCompra();
                maxcliente = clientes.get(i).getNombre();
            }
        }
        System.out.println(maxcliente);
    }
    public static void promedioMontos(ArrayList<Cliente> clientes){
        float sum = 0;
        for (int i = 0; i<clientes.size(); i++){
            sum += clientes.get(i).getMontoCompra();
        }
        System.out.println(sum/clientes.size());
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            ArrayList<Cliente> clientes = new ArrayList<Cliente>();
            int opcion = 0;
            boolean salir = false;
            while (!salir) {
                mostrarMenu();
                opcion = Integer.parseInt(sc.nextLine());
                switch (opcion) {
                    case 1:
                        System.out.println("Ingrese el id del administrador");
                        String idAdmin = sc.nextLine();
                        System.out.println("Ingrese el nombre del administrador");
                        String nombreAdmin = sc.nextLine();
                        Administrador a = new Administrador(idAdmin,  nombreAdmin);
                        break;
                    case 2:
                        System.out.println("Ingrese el id del cliente");
                        String id = sc.nextLine();
                        System.out.println("Ingrese el nombre del cliente");
                        String nombre = sc.nextLine();
                        System.out.println("Ingrese el monto de compra del cliente");
                        float montoCompra = Float.parseFloat(sc.nextLine());
                        Cliente c = new Cliente(id,nombre,montoCompra);
                        clientes.add(c);
                        break;
                    case 3:
                        System.out.println("Cliente con mayor monto de compra: ");
                        compararMontos(clientes);
                        break;
                    case 4:
                        System.out.println("Promedio montos de compra:  ");
                        promedioMontos(clientes);
                        break;
                    case 5:
                        salir = true;
                        break;

                    default:
                        System.out.println("opción invalida");
                        break;
                }
            }
        } catch (BrayanException e) {
            System.out.println(e.getMessage());
        }catch (NoPuedeSerAdminExcepcion e){
            System.out.println(e.getMessage());
        } finally {
            System.out.println("fin");
        }
    }
}