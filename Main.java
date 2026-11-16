//Día 1: Variables y Operadores Aritméticos
public class Main {

    public static void main(String[] args) {
        double ingresosMensuales = 100;

        double alimentacion = 200;
        double transporte = 500;
        double entrenamiento = 10;

        double totalGastos = alimentacion + transporte + entrenamiento;
        double saldoRestante = ingresosMensuales - totalGastos;

        double porcentajeAhorro = (saldoRestante/ingresosMensuales) * 100;

        System.out.println("Total de gastos: $" + totalGastos);
        System.out.println("Saldo restante: $" + saldoRestante);
        System.out.println("Porcentaje de ahorro: " + porcentajeAhorro + "%");

        //Día 2: Condicionales
        if (saldoRestante > 0) {
            System.out.println("Tienes dinero disponible");
        } else if (saldoRestante == 0) {
            System.out.println("Has utilizado todos tus ingresos");
        } else {
            System.out.println("Tus gastos han superado tus ingresos");
        }

        //Operadores Lógicos
        if (porcentajeAhorro >= 20) {
            System.out.println("Meta de ahorro alcanzada: " + porcentajeAhorro + "%");
        } else if (porcentajeAhorro > 0 && porcentajeAhorro < 20) {
            System.out.println("Puedes mejorar tus ahorros: " + porcentajeAhorro + "%");
        } else {
            System.out.println("No has generado ahorros");
        }


    }
}
