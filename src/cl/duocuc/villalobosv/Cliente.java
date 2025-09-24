package cl.duocuc.villalobosv;

import java.util.DoubleSummaryStatistics;
import java.util.Scanner;



public class Cliente {
    private String rut;
    private String nombre;
    private int edad;

    public Cliente() {

    }

    public  Cliente(String rut, String nombre, int edad) {
        this.rut=rut;
        this.nombre=nombre;
        this.edad=edad;
    }


    public String getRut() {
        return rut;
    }

    public void setRut(String rut) {
        this.rut=rut;

    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public void ingresarCliente(){
        Scanner sc = new Scanner(System.in);
        System.out.println("--- INGRESO DE CLIENTE ---");

        System.out.println("Ingrese RUT del cliente:");
        String opcionRut = sc.nextLine();

        System.out.println("Ingrese nombre del cliente:");
        String opcionNombre = sc.nextLine();

        System.out.println("Ingrese edad del cliente:");
        int opcionEdad = sc.nextInt();
        sc.nextLine();

        System.out.println("Cliente ingresado con exito:");

        System.out.println("Preione enter para continuar:");
        sc.nextLine();




    }
}
