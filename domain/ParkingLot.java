package domain;
import java.util.ArrayList;
import java.util.List;


public class ParkingLot {
    private int places;
    private String parkingLotName;
    private List<Ticket> tickets;

    public ParkingLot(int places, String parkingLotName) {
        this.places = places;
        this.parkingLotName = parkingLotName;
        this.tickets = new ArrayList<>();
    }

    // Retorna cuántos puestos quedan disponibles
    public int calculatePlaces() {
        long occupied = tickets.stream()
                .filter(t -> t.getExitTime() == null)
                .count();
        return places - (int) occupied;
    }

    // Registra la entrada de un vehículo
    public Ticket entry(Vehicle vehicle) {
        if (calculatePlaces() <= 0) {
            System.out.println("Parqueadero lleno. No hay puestos disponibles.");
            return null;
        }
        Ticket ticket = new Ticket(vehicle);
        tickets.add(ticket);
        System.out.println("Entrada registrada: " + vehicle.getVehiclePlate());
        return ticket;
    }

    // Registra la salida y calcula el costo
    public double exit(String plate) {
        Ticket ticket = tickets.stream()
                .filter(t -> t.getPlate().equals(plate) && t.getExitTime() == null)
                .findFirst()
                .orElse(null);

        if (ticket == null) {
            System.out.println("No se encontró vehículo activo con placa: " + plate);
            return 0;
        }

        ticket.registerExit();
        double cost = ticket.calculateCost();
        System.out.printf("Salida registrada. %s%n", ticket);
        return cost;
    }

    // Imprime reporte de todos los tickets
    public void report() {
        System.out.println("=== Reporte: " + parkingLotName + " ===");
        System.out.println("Puestos disponibles: " + calculatePlaces() + "/" + places);
        System.out.println("--- Historial de tickets ---");
        tickets.forEach(System.out::println);
    }

    public List<Ticket> getTickets(){ 
        return tickets; 
    }
    public String getParkingLotName(){ 
        return parkingLotName; 
    }
    public int getTotalPlaces(){ 
        return places; 
    }
}