/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejemplo02;

/**
 *
 * @author VEL-USER
 */
public class Ejemplo02 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        String cadena = "";
        double celsius;
        double farenheit;
        for (int i= 0; i<=20; i++) {
            farenheit = 20+(i*4);
            celsius = (5.0/9.0*(farenheit-32));
            cadena = String.format("%s\nOperación (%d) Farenheit = %.2f ===> "
                    + "Celsius: %.2f", cadena, i, farenheit, celsius);
        }
        System.out.printf("%s", cadena);
    }
    
}
