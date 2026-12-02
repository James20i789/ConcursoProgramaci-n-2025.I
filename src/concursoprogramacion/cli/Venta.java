package concursoprogramacion.cli;

import java.math.BigDecimal;
import java.math.RoundingMode;

record Venta(BigDecimal importe, BigDecimal descuento, BigDecimal subtotal, BigDecimal igv) {
    private static final BigDecimal UMBRAL_DESCUENTO = new BigDecimal("150000");
    private static final BigDecimal TASA_DESCUENTO = new BigDecimal("0.25");
    private static final BigDecimal TASA_IGV = new BigDecimal("0.18");

    static Venta calcular(BigDecimal importe) {
        BigDecimal monto = importe.setScale(2);
        BigDecimal descuento = monto.compareTo(UMBRAL_DESCUENTO) > 0
                ? centimos(monto.multiply(TASA_DESCUENTO))
                : BigDecimal.ZERO.setScale(2);
        BigDecimal subtotal = monto.subtract(descuento);
        BigDecimal igv = centimos(subtotal.multiply(TASA_IGV));
        return new Venta(monto, descuento, subtotal, igv);
    }

    BigDecimal total() {
        return subtotal.add(igv);
    }

    private static BigDecimal centimos(BigDecimal importe) {
        return importe.setScale(2, RoundingMode.HALF_UP);
    }
}
