package src.main.java;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.Optional;

public class Main {

    public static void main(String[] args) {

        // day 10: exception handling
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese ingresos mensuales: ");
        double ingresosMensuales = scanner.nextDouble();

        Transaction gasto1 = crearTransaccionValida(scanner, "Alimentación");
        Transaction gasto2 = crearTransaccionValida(scanner, "Transporte");
        Transaction gasto3 = crearTransaccionValida(scanner, "Entrenamiento");

        gasto1.mostrarDetalle();
        gasto2.mostrarDetalle();
        gasto3.mostrarDetalle();

        List<Transaction> transacciones = new ArrayList<>();
        transacciones.add(gasto1);
        transacciones.add(gasto2);
        transacciones.add(gasto3); 

        FinanceCalculator calculator = new FinanceCalculator();

        double totalGastos = calculator.calcularTotalGastos(transacciones);
        System.out.println("Total de gastos: " + totalGastos);

        long gastosMayores = transacciones.stream()
                .filter(t -> t.getMonto() > 50)
                .count();
        Optional<Transaction> montoMayor = transacciones.stream()
                .filter(t -> t.getMonto() > 100)
                .findFirst();

        montoMayor.ifPresent(t -> t.mostrarDetalle());
        System.out.println("Número de gastos mayores a $50: " + gastosMayores);

        double saldoRestante = calculator.calcularSaldo(ingresosMensuales, totalGastos);
        double porcentajeAhorro = calculator.calcularPorcentajeAhorro(ingresosMensuales, saldoRestante);
        String evaluacionSaldo = evaluarSaldo(saldoRestante);
        String evaluacionAhorro = evaluarAhorro(porcentajeAhorro);

        int opcion;
        do {
            mostrarMenu();
            System.out.print("Seleccione una opción: ");
            opcion = scanner.nextInt();
            switch (opcion) {
                case 1 -> System.out.println("Ingresos mensuales: " + ingresosMensuales);
                case 2 -> System.out.println("Gastos totales: " + totalGastos);
                case 3 -> System.out.println("Saldo restante: " + saldoRestante + "\n" + evaluacionSaldo);
                case 4 ->
                    System.out.println("Porcentaje de ahorro: " + porcentajeAhorro + "%" + "\n" + evaluacionAhorro);
                case 5 -> System.out.println(" Gracias por utilizar el programa");
                default -> System.out.println("Opción inválida");
            }

        } while (opcion != 5);

        scanner.close();
    }

    public static Transaction crearTransaccionValida(Scanner scanner, String categoria) {
        while (true) {
            try {
                System.out.print("Ingrese gastos de " + categoria.toLowerCase() + ": ");
                double monto = scanner.nextDouble();
                return new Transaction(categoria, monto);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    // Repeat the menu until the user selects the exit option.
    public static void mostrarMenu() {
        System.out.println("\n===== PERSONAL FINANCE MANAGER =====\n");
        System.out.println("1. Consultar ingresos mensuales");
        System.out.println("2. Consultar gastos totales");
        System.out.println("3. Consultar saldo restante");
        System.out.println("4. Consultar porcentaje de ahorro");
        System.out.println("5. Salir");
    }

    public static String evaluarSaldo(double saldoRestante) {
        if (saldoRestante > 0) {
            return "Tienes dinero disponible";
        } else if (saldoRestante == 0) {
            return "Has utilizado todos tus ingresos";
        } else {
            return "Tus gastos han superado tus ingresos";
        }
    }

    public static String evaluarAhorro(double porcentajeAhorro) {
        if (porcentajeAhorro >= 20) {
            return "Meta de ahorro alcanzada";
        } else if (porcentajeAhorro > 0 && porcentajeAhorro < 20) {
            return "Ahorro insuficiente";
        } else {
            return "No se ha logrado ahorrar";
        }
    }

}
