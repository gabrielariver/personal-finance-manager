package src.main.java;
import java.util.List;

public class FinanceCalculator {
    double calcularTotalGastos(List<Transaction> transacciones) {
        return transacciones.stream()
                .mapToDouble(Transaction::getMonto)
                .sum();
    }

        /*
         * Día 3:
         * Calculates the remaining balance after monthly expenses.
         *
         * @param ingresosMensuales Total monthly income.
         * @param totalGastos Total monthly expenses.
         * @return Remaining balance after expenses.
         */
    double calcularSaldo(double ingresosMensuales, double totalGastos) {
        return ingresosMensuales - totalGastos;
    }

    double calcularPorcentajeAhorro(double ingresosMensuales, double saldoRestante) {
        return (saldoRestante / ingresosMensuales) * 100;
    }
    
}
