package ec.edu.espoch.practica05;

import java.util.Scanner;

public class Practica05 {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);
        int[] v = new int[8];
        int vt = 0;
        int vmax = 0;
        int vsp = 0;
        double p = 0.0;
        System.out.println("ingrese los valores de ventas");
        for (int o = 1; o < v.length; o++) {
            v[o] = entrada.nextInt();
            vt = vt + v[o];
            
        }
        for (int o = 1; o < v.length; o++) {
            System.out.println("venta" + o + ":" + v[o]);

        }
        p = (vt/v.length);
         for (int o = 1; o < v.length; o++){
             if (v[o] > vmax) {
                 vmax = v[o];
                 
             }
             if (v[o] > p )  {
                 vsp++;
             }
         }
         System.out.println("Promedio de ventas es: " + p);
         System.out.println("valor total es: " + vt);
         System.out.println("valor maximo es: " + vmax);
         System.out.println("Nro de dias Superior promedio es: " + vsp);
    }

}