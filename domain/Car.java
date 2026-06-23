package domain;
public class Car extends Vehicle {
    private int numPlace;
    private boolean isElectric;

    public Car(String vehiclePlate, String vehicleColor, String vehicleBrand,
               int numPlace, boolean isElectric) {
        super(vehiclePlate, vehicleColor, vehicleBrand);
        this.numPlace = numPlace;
        this.isElectric = isElectric;
    }

    public int getNumPlace(){ 
        return numPlace; 
    }
    public boolean isElectric(){ 
        return isElectric; 
    }
}