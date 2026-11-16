public class Main {

    public static void main(String[] args) {
        double ingresosMensuales = 800;

        double alimentacion = 200;
        double transporte = 40;
        double entrenamiento = 30;

        

        double totalGastos = alimentacion + transporte + entrenamiento;
        double saldoRestante = ingresosMensuales - totalGastos;

        double porcentajeAhorro = (saldoRestante/ingresosMensuales) * 100;

        System.out.println("Total de gastos: $" + totalGastos);
        System.out.println("Saldo restante: $" + saldoRestante);
        System.out.println("Porcentaje de ahorro: " + porcentajeAhorro + "%");
    }
}
