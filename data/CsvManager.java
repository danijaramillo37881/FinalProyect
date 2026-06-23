package data;

import domain.*;
import java.io.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class CsvManager {

    // ── EXPORT ──────────────────────────────────────────────

    public static void exportTickets(List<Ticket> tickets, String filePath) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(filePath))) {
            pw.println("placa,fecha,entrada,salida,costo,tipoVehiculo,cascos");
            for (Ticket t : tickets) {
                String tipo = t.getVehicle() instanceof Motorcycle ? "MOTO" : "CARRO";
                int cascos = t.getVehicle() instanceof Motorcycle m ? m.getHelmetsStored() : 0;
                pw.printf("%s,%s,%s,%s,%.0f,%s,%d%n",
                        t.getPlate(),
                        t.getDate(),
                        t.getEntryTime(),
                        t.getExitTime() != null ? t.getExitTime() : "",
                        t.getCost(),
                        tipo,
                        cascos);
            }
            System.out.println("Exportación exitosa: " + filePath);
        } catch (IOException e) {
            System.out.println("Error al exportar: " + e.getMessage());
        }
    }

    // ── IMPORT ──────────────────────────────────────────────

    // Importa vehículos desde CSV para carga inicial
    // Formato esperado: tipo,placa,color,marca,extra1,extra2
    // Carro:  CAR,ABC123,Rojo,Toyota,5,false
    // Moto:   MOTO,XYZ789,Negro,Honda,false
    public static List<Vehicle> importVehicles(String filePath) {
        List<Vehicle> vehicles = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            br.readLine(); // saltar encabezado
            String line;
            while ((line = br.readLine()) != null) {
                if (line.isBlank()) continue;
                String[] p = line.split(",");
                String tipo = p[0].trim().toUpperCase();
                if (tipo.equals("CAR")) {
                    vehicles.add(new Car(p[1].trim(), p[2].trim(), p[3].trim(),
                            Integer.parseInt(p[4].trim()),
                            Boolean.parseBoolean(p[5].trim())));
                } else if (tipo.equals("MOTO")) {
                    vehicles.add(new Motorcycle(p[1].trim(), p[2].trim(), p[3].trim(),
                            Boolean.parseBoolean(p[4].trim())));
                }
            }
            System.out.println("Importación exitosa: " + vehicles.size() + " vehículos.");
        } catch (IOException e) {
            System.out.println("Error al importar: " + e.getMessage());
        }
        return vehicles;
    }
}