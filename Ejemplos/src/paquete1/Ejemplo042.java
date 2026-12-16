/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package paquete1;

/**
 *
 * @author reroes
 */
public class Ejemplo042 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // Declarar y generar arreglos en Java
        
        // arreglo de tipo entero
        // int[] arreglo1 = new int[5];
        int suma = 0;
        int[] arreglo1 = {1000, 1, 2, 2000, 300};
        String acumulador = "";
        // System.out.println(arreglo1.length);
        // arreglo1[2] = 1000;
        for (int i = 0; i < arreglo1.length; i++) {
            suma = suma + arreglo1[i];
            acumulador = String.format("%sSubíndice o Índice %d, "
                    + "con valor %d\n", 
                    acumulador,i, arreglo1[i]);
            
          
        }
        
        double prom= (double)suma / arreglo1.length;
        acumulador = String.format("%sLa suma total es: %d\nEl promedio es %.2f", 
                acumulador, suma, prom);
        System.out.printf("%s\n", 
                acumulador);
        
        //la palabra double hace que suma se comporte como un decimal
        
    }

}
