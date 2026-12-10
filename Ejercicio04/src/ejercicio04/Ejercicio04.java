/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio04;

import java.util.Locale;
import java.util.Scanner;
/**
 *
 * @author VEL-USER
 */
public class Ejercicio04 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner entrada = new Scanner(System.in);
        entrada.useLocale(Locale.US);

        String cadenaFinal = "";
        int opcion;
        double saldo;
        double monto;
        String nombre;

        System.out.println("Ingrese el nombre del cliente:");
        nombre = entrada.nextLine();
        System.out.println("Ingrese el saldo inicial:");
        saldo = entrada.nextDouble();

        cadenaFinal = String.format("%sCliente: %s\nSaldo inicial: %.2f\n", cadenaFinal, nombre, saldo);

        do {
            System.out.println("\nOPERACIONES BANCARIAS\n");
            System.out.println("1. Consultar saldo");
            System.out.println("2. Depositar dinero");
            System.out.println("3. Retirar dinero");
            System.out.println("4. Finalizar operaciones\n");
            System.out.println("Seleccione una opción:");
            opcion = entrada.nextInt();

            switch (opcion) {
                case 1:
                    System.out.printf("Saldo disponible: %.2f\n", saldo);
                    cadenaFinal = String.format("%sConsulta de saldo: %.2f\n", cadenaFinal, saldo);
                    break;
                case 2:
                    System.out.println("Ingrese el monto a depositar:");
                    monto = entrada.nextDouble();
                    if (monto > 0) {
                        saldo = saldo + monto;
                        System.out.printf("Nuevo saldo: %.2f\n", saldo);
                        cadenaFinal = String.format("%sDepósito: %.2f\n", cadenaFinal, monto);
                    } else {
                        System.out.println("Monto no válido");
                    }
                    break;
                case 3:
                    System.out.println("Ingrese el monto a retirar:");
                    monto = entrada.nextDouble();
                    if (monto > 0 && monto <= saldo) {
                        saldo = saldo - monto;
                        System.out.printf("Nuevo saldo: %.2f\n", saldo);
                        cadenaFinal = String.format("%sRetiro: %.2f\n", cadenaFinal, monto);
                    } else {
                        System.out.println("Saldo insuficiente o monto no válido");
                        cadenaFinal = String.format("%sRetiro rechazado: %.2f\n", cadenaFinal, monto);
                    }
                    break;
                case 4:
                    System.out.println("Finalizando operaciones...");
                    break;
                default:
                    System.out.println("Opción no válida");
            }
        } while (opcion != 4);

        System.out.printf("\nREPORTE DE OPERACIONES\n%s", cadenaFinal);
    }
    
}
