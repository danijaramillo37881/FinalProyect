import domain.*;
import ui.ConsoleMenu;
import ui.ParkingLotGUI;

public class Main {
    public static void main(String[] args) {
        ParkingLot lot = new ParkingLot(10, "Parqueadero Central");

        boolean useGUI = args.length > 0 && args[0].equals("--gui");

        if (useGUI) {
            new ParkingLotGUI(lot);
        } else {
            new ConsoleMenu(lot).start();
        }
    }
}