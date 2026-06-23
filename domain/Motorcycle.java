package domain;
public class Motorcycle extends Vehicle {
    private boolean isHighDisplacement;
    private int helmetsStored;

    private static final double HELMET_COST = 2000.0; // costo por casco guardado

    public Motorcycle(String vehiclePlate, String vehicleColor, String vehicleBrand,
                      boolean isHighDisplacement) {
        super(vehiclePlate, vehicleColor, vehicleBrand);
        this.isHighDisplacement = isHighDisplacement;
        this.helmetsStored = 0;
    }

    // Registra cuántos cascos deja el usuario y retorna el costo extra
    public double helmetStored(int numHelmets) {
        this.helmetsStored = numHelmets;
        return numHelmets * HELMET_COST;
    }

    public int getHelmetsStored(){ 
        return helmetsStored; 
    }
    public boolean isHighDisplacement(){ 
        return isHighDisplacement; 
    }
}