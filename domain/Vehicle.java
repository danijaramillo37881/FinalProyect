package domain;
public abstract class Vehicle {
    private String vehiclePlate;
    private String vehicleColor;
    private String vehicleBrand;

    public Vehicle(String vehiclePlate, String vehicleColor, String vehicleBrand) {
        this.vehiclePlate = vehiclePlate;
        this.vehicleColor = vehicleColor;
        this.vehicleBrand = vehicleBrand;
    }

    public String getVehiclePlate(){ 
        return vehiclePlate; 
    }
    public String getVehicleColor(){ 
        return vehicleColor; 
    }
    public String getVehicleBrand(){ 
        return vehicleBrand; 
    }

    @Override
    public String toString() {
        return vehicleBrand + " [" + vehiclePlate + "] - " + vehicleColor;
    }
}