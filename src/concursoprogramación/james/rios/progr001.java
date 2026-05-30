/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package concursoprogramación.james.rios;

/**
 *
 * @author Usuario
 */
public class progr001 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        // Venta inicial
        double venta = 15000000; // 15,000,000 soles
        double descuento = 0.25; // 25%
        double igv = 0.18;       // 18%

        // Verificamos si supera 150,000
        double montoConDescuento;
        if (venta > 150000) {
            montoConDescuento = venta * (1 - descuento);
        } else {
            montoConDescuento = venta; // No aplica descuento
        }

        // Calcular IGV
        double montoIGV = montoConDescuento * igv;

        // Calcular total a pagar
        double total = montoConDescuento + montoIGV;

        // Mostrar resultados
        System.out.println("Venta inicial: S/ " + venta);
        System.out.println("Monto con descuento: S/ " + montoConDescuento);
        System.out.println("IGV (18%): S/ " + montoIGV);
        System.out.println("Total a pagar: S/ " + total);
    }
}
    
    

