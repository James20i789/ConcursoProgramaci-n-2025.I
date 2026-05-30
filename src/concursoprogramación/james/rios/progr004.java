/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package concursoprogramación.james.rios;

/**
 *
 * @author Usuario
 */
public class progr004 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
         int num = 25; // número decimal a convertir
        String binario = "";
        
        while (num > 0) {
            binario = (num % 2) + binario; // obtenemos resto y lo concatenamos
            num /= 2; // dividimos entre 2
        }

        System.out.println("Binario: " + binario);
    }
}
    
   