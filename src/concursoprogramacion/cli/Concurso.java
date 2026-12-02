package concursoprogramacion.cli;

import java.io.PrintStream;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.regex.Pattern;

public final class Concurso {
    private static final int ENTRADA_INVALIDA = 2;
    private static final Pattern IMPORTE = Pattern.compile("[0-9]+(?:\\.[0-9]{1,2})?");
    private static final String AYUDA = """
            Uso: java -jar concurso-programacion.jar <comando>
              venta <monto>                Importe en soles con hasta dos decimales
              notas <n1> <n2> <n3> <n4>    Mayor de cuatro notas enteras
              binario <entero>             Conversión de decimal a binario
              --help                       Muestra esta ayuda
            """;

    private Concurso() {
    }

    public static void main(String[] args) {
        int estado = ejecutar(args, System.out, System.err);
        if (estado != 0) {
            System.exit(estado);
        }
    }

    private static int ejecutar(String[] args, PrintStream salida, PrintStream errores) {
        if (args.length == 0) {
            salida.print(AYUDA);
            return 0;
        }

        try {
            switch (args[0]) {
                case "venta" -> mostrarVenta(args, salida);
                case "notas" -> mostrarMejorNota(args, salida);
                case "binario" -> mostrarBinario(args, salida);
                case "--help" -> {
                    verificarCantidad(args, 0, "--help");
                    salida.print(AYUDA);
                }
                default -> throw new IllegalArgumentException("Comando desconocido.");
            }
            return 0;
        } catch (IllegalArgumentException error) {
            errores.println("Error: " + error.getMessage());
            errores.println("Consulta --help para ver los comandos.");
            return ENTRADA_INVALIDA;
        }
    }

    private static void mostrarVenta(String[] args, PrintStream salida) {
        verificarCantidad(args, 1, "venta <monto>");
        if (!IMPORTE.matcher(args[1]).matches()) {
            throw new IllegalArgumentException(
                    "Indica un monto no negativo con hasta dos decimales y usa punto como separador.");
        }

        Venta venta = Venta.calcular(new BigDecimal(args[1]));
        salida.println("Venta inicial: S/ " + venta.importe().toPlainString());
        salida.println("Descuento: S/ " + venta.descuento().toPlainString());
        salida.println("Subtotal: S/ " + venta.subtotal().toPlainString());
        salida.println("IGV: S/ " + venta.igv().toPlainString());
        salida.println("Total a pagar: S/ " + venta.total().toPlainString());
    }

    private static void mostrarMejorNota(String[] args, PrintStream salida) {
        verificarCantidad(args, 4, "notas <n1> <n2> <n3> <n4>");
        int mejor;
        try {
            mejor = Arrays.stream(args, 1, args.length)
                    .mapToInt(Integer::parseInt)
                    .max()
                    .orElseThrow();
        } catch (NumberFormatException error) {
            throw new IllegalArgumentException("Las cuatro notas deben ser enteros de 32 bits.");
        }
        salida.println("La mejor nota es: " + mejor);
    }

    private static void mostrarBinario(String[] args, PrintStream salida) {
        verificarCantidad(args, 1, "binario <entero>");
        BigInteger numero;
        try {
            numero = new BigInteger(args[1]);
        } catch (NumberFormatException error) {
            throw new IllegalArgumentException("Indica un entero en base 10.");
        }
        salida.println("Binario: " + numero.toString(2));
    }

    private static void verificarCantidad(String[] args, int cantidad, String uso) {
        if (args.length != cantidad + 1) {
            throw new IllegalArgumentException("Uso: " + uso);
        }
    }
}
