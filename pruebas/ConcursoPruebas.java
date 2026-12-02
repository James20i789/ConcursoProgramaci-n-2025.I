import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

public final class ConcursoPruebas {
    private final Path jar;
    private int casos;

    private ConcursoPruebas(Path jar) {
        this.jar = jar;
    }

    public static void main(String[] args) throws Exception {
        ConcursoPruebas pruebas = new ConcursoPruebas(Path.of(args[0]));
        pruebas.verificar();
        System.out.println("Casos del JAR verificados: " + pruebas.casos);
    }

    private void verificar() throws Exception {
        ayuda();
        ayuda("--help");

        venta("15000000", "15000000.00", "3750000.00", "11250000.00", "2025000.00", "13275000.00");
        venta("0", "0.00", "0.00", "0.00", "0.00", "0.00");
        venta("149999.99", "149999.99", "0.00", "149999.99", "27000.00", "176999.99");
        venta("150000", "150000.00", "0.00", "150000.00", "27000.00", "177000.00");
        venta("150000.01", "150000.01", "37500.00", "112500.01", "20250.00", "132750.01");
        venta("150000.02", "150000.02", "37500.01", "112500.01", "20250.00", "132750.01");
        venta("0.25", "0.25", "0.00", "0.25", "0.05", "0.30");

        correcto("La mejor nota es: 18\n", "notas", "15", "18", "12", "17");
        correcto("La mejor nota es: 20\n", "notas", "20", "12", "20", "19");
        correcto("La mejor nota es: -1\n", "notas", "-6", "-2147483648", "-4", "-1");
        correcto("La mejor nota es: 2147483647\n", "notas", "0", "19", "2147483647", "-20");

        correcto("Binario: 11001\n", "binario", "25");
        correcto("Binario: 0\n", "binario", "0");
        correcto("Binario: -11001\n", "binario", "-25");
        correcto("Binario: 1" + "0".repeat(64) + "\n", "binario", "18446744073709551616");

        rechaza("Comando desconocido.", "promedio");
        rechaza("Uso: --help", "--help", "venta");
        rechaza("Uso: venta <monto>", "venta");
        rechaza("monto no negativo", "venta", "-1");
        rechaza("hasta dos decimales", "venta", "1.005");
        rechaza("punto como separador", "venta", "1,25");
        rechaza("monto no negativo", "venta", "1e5");
        rechaza("Uso: notas", "notas", "1", "2", "3");
        rechaza("enteros de 32 bits", "notas", "1", "2", "3", "2147483648");
        rechaza("enteros de 32 bits", "notas", "1", "2", "3", "4.5");
        rechaza("Uso: binario <entero>", "binario", "25", "26");
        rechaza("entero en base 10", "binario", "2.5");
    }

    private void venta(String entrada, String monto, String descuento, String subtotal,
                       String igv, String total) throws Exception {
        correcto("""
                 Venta inicial: S/ %s
                 Descuento: S/ %s
                 Subtotal: S/ %s
                 IGV: S/ %s
                 Total a pagar: S/ %s
                 """.formatted(monto, descuento, subtotal, igv, total), "venta", entrada);
    }

    private void ayuda(String... argumentos) throws Exception {
        Resultado resultado = ejecutar(argumentos);
        if (resultado.codigo() != 0 || !resultado.errores().isEmpty()
                || !resultado.salida().contains("venta <monto>")
                || !resultado.salida().contains("notas <n1> <n2> <n3> <n4>")
                || !resultado.salida().contains("binario <entero>")) {
            throw fallo(argumentos, resultado);
        }
    }

    private void correcto(String esperado, String... argumentos) throws Exception {
        Resultado resultado = ejecutar(argumentos);
        if (resultado.codigo() != 0 || !resultado.errores().isEmpty()
                || !resultado.salida().equals(esperado)) {
            throw fallo(argumentos, resultado);
        }
    }

    private void rechaza(String mensaje, String... argumentos) throws Exception {
        Resultado resultado = ejecutar(argumentos);
        if (resultado.codigo() != 2 || !resultado.salida().isEmpty()
                || !resultado.errores().startsWith("Error: ")
                || !resultado.errores().contains(mensaje)) {
            throw fallo(argumentos, resultado);
        }
    }

    private Resultado ejecutar(String... argumentos) throws Exception {
        String java = ProcessHandle.current().info().command()
                .orElseGet(() -> Path.of(System.getProperty("java.home"), "bin", "java").toString());
        List<String> comando = new ArrayList<>(List.of(java, "-jar", jar.toString()));
        comando.addAll(List.of(argumentos));
        Process proceso = new ProcessBuilder(comando).start();
        proceso.getOutputStream().close();
        if (!proceso.waitFor(10, TimeUnit.SECONDS)) {
            proceso.destroyForcibly();
            throw new AssertionError("El comando excedió el tiempo de espera: " + List.of(argumentos));
        }
        try (var salida = proceso.getInputStream(); var errores = proceso.getErrorStream()) {
            casos++;
            return new Resultado(proceso.exitValue(),
                    new String(salida.readAllBytes(), StandardCharsets.UTF_8).replace("\r\n", "\n"),
                    new String(errores.readAllBytes(), StandardCharsets.UTF_8));
        }
    }

    private static AssertionError fallo(String[] argumentos, Resultado resultado) {
        return new AssertionError("Resultado inesperado para " + List.of(argumentos) + "\n" + resultado);
    }

    private record Resultado(int codigo, String salida, String errores) {
    }
}
