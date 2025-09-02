/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tareasemana12;

/**
 *
 * @author User
 */
public class TareaSemana12 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
 String[] ciudades = {"Quito", "Guayaquil"};
        String[] dias = {"Lun", "Mar", "Mie", "Jue", "Vie", "Sab", "Dom"};
        int semanas = 2;

       
        int[][][] temperaturas = {
            { 
                {20, 21}, 
                {22, 23},
                {19, 20},
                {18, 19},
                {21, 22},
                {20, 21},
                {17, 18}
            },
            { 
                {28, 29},
                {30, 31},
                {27, 28},
                {29, 30},
                {31, 32},
                {30, 31},
                {28, 29}
            }
        }; 
        for (int c = 0; c < ciudades.length; c++) {
            System.out.println("Ciudad: " + ciudades[c]);
            for (int s = 0; s < semanas; s++) {
                int suma = 0;
                for (int d = 0; d < dias.length; d++) {
                    suma += temperaturas[c][d][s];
                }
                double promedio = (double) suma / dias.length;
                System.out.println("  Semana " + (s+1) + ": " + promedio + "°C");
            }
        }
    }
}
       
