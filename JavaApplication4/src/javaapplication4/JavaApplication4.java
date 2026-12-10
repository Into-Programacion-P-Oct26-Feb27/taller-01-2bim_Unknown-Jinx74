/*
- Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
- Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javaapplication4;

/**
 *
- @author VEL-USER
 */
public class JavaApplication4 {

    /**
- @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        String cadena = "";
        int a = 0;
        int b = 0;
        int c = 0;
        int d = 0;
        for (int i = 30; i >= 10; i--) {
            int suma = 0;
            
            for (int contador = 1; contador<=4; contador++) {
                suma = contador * i;
                if (contador < 4) {
                    cadena = String.format("%s%d-", cadena, suma);
                } else {
                    cadena = String.format("%s%d", cadena, suma);
                }
                if (contador == 1) {
                    a = a + suma;
                } else if (contador == 2) {
                    b = b + suma;
                } else if (contador == 3) {
                    c = c + suma;
                } else if (contador == 4) {
                    d = d + suma;
                }
            }
            cadena = String.format("%s\n", cadena);
        }
        cadena = String.format("%sTotales = %d-%d-%d-%d\n", cadena, a, b, c, d);
        System.out.printf("%s", cadena);
    }
    
}