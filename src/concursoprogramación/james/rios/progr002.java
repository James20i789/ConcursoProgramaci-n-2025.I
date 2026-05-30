/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package concursoprogramación.james.rios;

/**
 *
 * @author Usuario
 */
public class progr002 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // Definimos 4 notas
        int nota1 = 15;
        int nota2 = 18;
        int nota3 = 12;
        int nota4 = 17;

        // Suponemos que la mejor es la primera
        int mejor = nota1;

        // Comparamos con las demás
        if (nota2 > mejor) {
            mejor = nota2;
        }
        if (nota3 > mejor) {
            mejor = nota3;
        }
        if (nota4 > mejor) {
            mejor = nota4;
        }

        // Mostrar resultados
        System.out.println("Notas del alumno:");
        System.out.println(nota1 + ", " + nota2 + ", " + nota3 + ", " + nota4);
        System.out.println("La mejor nota es: " + mejor);
    }
}
    

