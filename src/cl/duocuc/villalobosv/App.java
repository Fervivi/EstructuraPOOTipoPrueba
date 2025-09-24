package cl.duocuc.villalobosv;

import java.util.Scanner;

public class App {
    Scanner sc = new Scanner(System.in);
    Cliente cliente = new Cliente();


    public void ejecutar() {
        boolean auxiliar = true;
        do {
            System.out.println("=== SISTEMA DE PEDIDOS DE ESCULTURAS ARTÍSTICAS ===");
            System.out.println("1. Ingresar Cliente  ");
            System.out.println("2. Ingresar Escultor   ");
            System.out.println("3. Ingresar Escultura   ");
            System.out.println("4. Generar Pedido   ");
            System.out.println("5. Salir     ");

            System.out.println("Ingresa una opción: ");
            int opcion = sc.nextInt();


            switch (opcion) {
                case 1:
                    System.out.println("Ingresar Cliente");
                    cliente.ingresarCliente();
                    break;
                case 2:
                    System.out.println("Ingresar Escultor");
                    break;
                case 3:
                    System.out.println("Ingresar Escultura");
                    break;
                case 4:
                    System.out.println("Generar Pedido");
                    break;
                case 5:
                    System.out.println("Salir");
                    auxiliar = false;
                    break;

                default:
                    System.out.println("Valor incorrecto");
                    break;

            }
        } while (auxiliar);

    }

}
