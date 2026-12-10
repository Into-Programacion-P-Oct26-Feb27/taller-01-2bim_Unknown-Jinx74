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
        
        String name;
        double saldoIni;
        int operacion =0;
        double deposito;
        int suma1 = 0;
        int suma2 = 0;
        int suma3 = 0;
        int suma4 = 0;
        
        
        
        System.out.println("Ingrese su nombre");
        name = entrada.nextLine();
        
        System.out.println("Ingrese el saldo inicial");
        saldoIni = entrada.nextDouble();
        
        
        do {
            System.out.println("Que operación quiere realizar");
            operacion = entrada.nextInt();
            switch (operacion) {
                case 1:
                    System.out.printf("Su saldo es de $%.2f", saldo);
                    suma1 = suma1 +1;
                    break;
                
                case 2:
                    System.out.println("Ingrese la cantidad a depositar:");
                    deposito = entrada.nextDouble();
                    saldoIni = saldoIni + deposito;
                    suma2 = suma2+1;
                    break;
                case 3:
                    System.out.println("Ingrese la cantidad a retirar:");
                    retiro = entrada.nextDouble();
                    saldoIni = saldoIni - deposito;
                    suma2 = suma2+1;
                    break;
                case 2:
                    System.out.println("Ingrese la cantidad a depositar:");
                    deposito = entrada.nextDouble();
                    saldoIni = saldoIni + deposito;
                    suma2 = suma2+1;
                    break;
            }
        }
       
    }
    
}
