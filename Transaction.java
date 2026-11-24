public class Transaction {
    // Attributes
    String categoria;
    double monto;

    // Constructor
    Transaction(String categoria, double monto){
        this.categoria = categoria;
        this.monto = monto;
    }

    // Instance method
    void mostrarDetalle() {
        System.out.println(categoria + ": $"+ monto);
    }
    
}