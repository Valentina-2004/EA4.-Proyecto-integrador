
package funcional;

@FunctionalInterface
interface DescuentoFuncional {
    double calcular(double total);
}

public class CalculadoraDescuento {

    private final DescuentoFuncional regla =
        total -> total > 10 ? total * 0.15 : 0;

    public double calcularDescuento(double total) {
        return regla.calcular(total);
    }

    public double calcularTotalFinal(double total) {
        return total - calcularDescuento(total);
    }
}
