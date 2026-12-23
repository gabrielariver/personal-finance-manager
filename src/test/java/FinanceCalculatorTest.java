import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import java.util.ArrayList;
import java.util.List;

public class FinanceCalculatorTest {
    @Test 
    void debeCalcularSaldoCorrectamente(){
        // Arrange: preparar los datos
        // create an instance of FinanceCalculator
        FinanceCalculator calculator = new FinanceCalculator();
        //define ingresos and gastos
        double ingresos = 1000.0;
        double gastos = 250.0;

        // Act: ejecutar el método
        // call the calcularSaldo method and store the result in a variable
        double resultado = calculator.calcularSaldo(ingresos, gastos);

        // Assert: comprobar el resultado
        assertEquals(750.0, resultado);
    }
    
    @Test
    void debeCalcularPorcentajeAhorroCorrectamente(){
        // Arrange
        FinanceCalculator calculator = new FinanceCalculator();
        double ingresos = 1000.0;
        double saldoRestante = 750.0;

        // Act
        double resultado =calculator.calcularPorcentajeAhorro(ingresos, saldoRestante);
        // Assert
        assertEquals(75.0, resultado);
    }

    @Test
    void debeCalcularTotalGastosCorrectamente(){
        //Arrange
        FinanceCalculator calculator = new FinanceCalculator();
        List<Transaction> gastos = new ArrayList<>();
        gastos.add(new Transaction("Alimentación", 150.0));
        gastos.add(new Transaction("Transporte", 40.0));
        gastos.add(new Transaction("Entretenimiento", 60.0));

        // Act
        double resultado = calculator.calcularTotalGastos(gastos);

        // Assert
        assertEquals(250.0, resultado);
    }
}