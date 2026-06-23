package ui;

import data.CsvManager;
import domain.*;
import java.util.List;
import java.util.Scanner;

public class ConsoleMenu {
    private final ParkingLot lot;
    private final Scanner sc = new Scanner(System.in);

    public ConsoleMenu(ParkingLot lot) {
        this.lot = lot;
    }

    public void start() {
        int option;
        do {
            printMenu();
            option = readInt();
            switch (option) {
                case 1 -> registerEntry();
                case 2 -> registerExit();
                case 3 -> lot.report();
                case 4 -> exportCsv();
                case 5 -> importCsv();
                case 0 -> System.out.println("Hasta luego.");
                default -> System.out.println("Opción inválida.");
            }
        } while (option != 0);
    }

    private void printMenu() {
        System.out.println("""
                
                === Parqueadero ===
                1. Registrar entrada
                2. Registrar salida
                3. Ver reporte
                4. Exportar tickets a CSV
                5. Importar vehículos desde CSV
                0. Salir
                Opción:\s""");
    }

    private void registerEntry() {
        System.out.print("Tipo de vehículo (1=Carro, 2=Moto): ");
        int tipo = readInt();
        System.out.print("Placa: ");       String placa = sc.next();
        System.out.print("Color: ");       String color = sc.next();
        System.out.print("Marca: ");       String marca = sc.next();

        Vehicle v;
        if (tipo == 1) {
            System.out.print("N° de puestos: "); int np = readInt();
            System.out.print("¿Es eléctrico? (true/false): "); boolean elec = sc.nextBoolean();
            v = new Car(placa, color, marca, np, elec);
        } else {
            System.out.print("¿Alto cilindraje? (true/false): "); boolean alto = sc.nextBoolean();
            v = new Motorcycle(placa, color, marca, alto);
        }

        Ticket t = lot.entry(v);

        // Si es moto, preguntar por cascos
        if (t != null && v instanceof Motorcycle moto) {
            System.out.print("¿Cuántos cascos desea guardar? ");
            int cascos = readInt();
            if (cascos > 0) {
                double extra = moto.helmetStored(cascos);
                System.out.printf("Costo extra por cascos: $%.0f%n", extra);
            }
        }
    }

    private void registerExit() {
        System.out.print("Placa del vehículo: ");
        String placa = sc.next();
        double costo = lot.exit(placa);
        if (costo > 0) {
            System.out.printf("Total a pagar: $%.0f%n", costo);
        }
    }

    private void exportCsv() {
        System.out.print("Nombre del archivo (ej: reporte.csv): ");
        String file = sc.next();
        CsvManager.exportTickets(lot.getTickets(), file);
    }

    private void importCsv() {
        System.out.print("Ruta del archivo CSV: ");
        String file = sc.next();
        List<Vehicle> vehicles = CsvManager.importVehicles(file);
        for (Vehicle v : vehicles) {
            lot.entry(v);
        }
    }

    private int readInt() {
        while (!sc.hasNextInt()) { sc.next(); }
        return sc.nextInt();
    }
}