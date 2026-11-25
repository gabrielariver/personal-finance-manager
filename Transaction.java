//Day 6: Getters, Setters, Encapsulation, Modifiers
public class Transaction {
    // Attributes
    private String categoria;
    private double monto;

    // Constructor
    Transaction(String categoria, double monto){
        this.categoria = categoria;
        this.monto = monto;
    }

    // day 6: get & set
    public String getCategoria() {
        return categoria; 
    }
    public double getMonto() {
        return monto; 
    }    

    public void setMonto(double monto) {
        this.monto = monto; 
    }

      // Instance method
    void mostrarDetalle() {
        System.out.println(categoria + ": $"+ monto);
    } 
}