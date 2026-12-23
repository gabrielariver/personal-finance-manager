package src.main.java;
//Day 6: Getters, Setters, Encapsulation, Modifiers
public class Transaction {
    // Attributes
    private String categoria;
    private double monto;

    // Constructor
    Transaction(String categoria, double monto){
        this.categoria = categoria;
        this.monto = monto;
        setMonto(monto); // Validate monto using setter
    }

    // day 6: get & set
    public String getCategoria() {
        return categoria; 
    }
    public double getMonto() {
        return monto; 
    }    

    public void setMonto(double monto) {
        if (monto < 0) {
            throw new IllegalArgumentException("El monto no puede ser negativo: " + monto);
        }
        this.monto = monto; 
    }

      // Instance method
    void mostrarDetalle() {
        System.out.println(categoria + ": $"+ monto);
    } 
}