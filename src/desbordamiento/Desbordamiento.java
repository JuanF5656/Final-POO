package desbordamiento;

import java.util.Scanner;

public class Desbordamiento {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Scanner sc2 = new Scanner(System.in);
        int numCasos = sc.nextInt();
        String[] entradas = new String[numCasos];
        for (int i = 0; i < numCasos; i++) {
            entradas[i] = sc2.nextLine();
            String regex = "[,\\.\\s]";
            String[] separado = entradas[i].split(regex);
            int primerNum = Integer.parseInt(separado[0]);
            int segundoNum = Integer.parseInt(separado[2]);
            if (primerNum > Integer.MAX_VALUE) {
                System.out.println("first number too big");
            }
            if (segundoNum > Integer.MAX_VALUE) {
                System.out.println("second number too big");
            }
            String operador = separado[1];
            switch (operador) {
                case "+":
                    int sum =  primerNum + segundoNum;
                    if (sum > Integer.MAX_VALUE) {
                        System.out.println("result too big");
                    }
                    break;
                        case "*":
                            int multiplicacion = primerNum * segundoNum;
                            if (multiplicacion > Integer.MAX_VALUE) {
                                System.out.println("result number too big");
                            }
                                break;
                                default:
                                    System.out.println("operador invalido");

                                    break;


            }

        }

    }
}
