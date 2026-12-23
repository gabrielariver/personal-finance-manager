package src.main.java;
public class TransactionDemo {
    public static void main(String[] args) {
        Transaction gasto1 = new Transaction("Alimentación", 180.50);
        gasto1.mostrarDetalle();
        Transaction gasto2 = new Transaction("Transporte", 45);
        gasto2.mostrarDetalle();
    }
}