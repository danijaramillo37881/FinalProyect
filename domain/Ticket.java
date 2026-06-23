package domain;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Duration;


public class Ticket {
    private String plate;
    private LocalDate date;
    private LocalDateTime entryTime;
    private LocalDateTime exitTime;
    private double cost;
    private Vehicle vehicle;

    private static final double RATE_PER_HOUR = 3000.0; // tarifa base por hora

    public Ticket(Vehicle vehicle) {
        this.vehicle = vehicle;
        this.plate = vehicle.getVehiclePlate();
        this.date = LocalDate.now();
        this.entryTime = LocalDateTime.now();
        this.cost = 0;
    }

    public double calculateCost() {
        if (exitTime == null) {
            exitTime = LocalDateTime.now();
        }

        long minutes = Duration.between(entryTime, exitTime).toMinutes();
        // Mínimo cobro: 1 hora
        double hours = Math.max(1.0, Math.ceil(minutes / 60.0));
        cost = hours * RATE_PER_HOUR;

        // Si es moto, sumar costo de cascos guardados
        if (vehicle instanceof Motorcycle moto) {
            cost += moto.getHelmetsStored() * 2000.0;
        }

        return cost;
    }

    public void registerExit() {
        this.exitTime = LocalDateTime.now();
    }

    // Getters
    public String getPlate(){ 
        return plate; 
    }

    public LocalDate getDate(){ 
        return date; 
    }
    public LocalDateTime getEntryTime(){ 
        return entryTime; 
    }
    public LocalDateTime getExitTime(){
         return exitTime; 
        }
    public double getCost(){ 
        return cost; 
    }
    public Vehicle getVehicle(){
         return vehicle; 
        }

    @Override
    public String toString() {
        return String.format("Ticket | Placa: %s | Entrada: %s | Salida: %s | Costo: $%.0f",
                plate, entryTime, exitTime != null ? exitTime : "En parqueadero", cost);
    }
}