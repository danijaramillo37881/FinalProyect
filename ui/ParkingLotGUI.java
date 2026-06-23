package ui;

import data.CsvManager;
import domain.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class ParkingLotGUI extends JFrame {
    private final ParkingLot lot;
    private DefaultTableModel tableModel;

    public ParkingLotGUI(ParkingLot lot) {
        this.lot = lot;
        buildUI();
    }

    private void buildUI() {
        setTitle("Parqueadero - " + lot.getParkingLotName());
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(800, 500);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // ── Panel de botones ──
        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        JButton btnEntry   = new JButton("Registrar Entrada");
        JButton btnExit    = new JButton("Registrar Salida");
        JButton btnExport  = new JButton("Exportar CSV");
        JButton btnImport  = new JButton("Importar CSV");
        JLabel  lblPlaces  = new JLabel();
        updatePlacesLabel(lblPlaces);

        btnPanel.add(btnEntry);
        btnPanel.add(btnExit);
        btnPanel.add(btnExport);
        btnPanel.add(btnImport);
        btnPanel.add(lblPlaces);
        add(btnPanel, BorderLayout.NORTH);

        // ── Tabla de tickets ──
        String[] cols = {"Placa", "Fecha", "Entrada", "Salida", "Costo", "Tipo"};
        tableModel = new DefaultTableModel(cols, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        add(new JScrollPane(new JTable(tableModel)), BorderLayout.CENTER);

        // ── Acciones ──
        btnEntry.addActionListener(e -> {
            showEntryDialog();
            refreshTable();
            updatePlacesLabel(lblPlaces);
        });

        btnExit.addActionListener(e -> {
            String placa = JOptionPane.showInputDialog(this, "Placa del vehículo:");
            if (placa != null && !placa.isBlank()) {
                double costo = lot.exit(placa.toUpperCase().trim());
                if (costo > 0)
                    JOptionPane.showMessageDialog(this, "Total a pagar: $" + (int) costo);
                refreshTable();
                updatePlacesLabel(lblPlaces);
            }
        });

        btnExport.addActionListener(e -> {
            JFileChooser fc = new JFileChooser();
            if (fc.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) {
                CsvManager.exportTickets(lot.getTickets(), fc.getSelectedFile().getAbsolutePath());
                JOptionPane.showMessageDialog(this, "Exportación exitosa.");
            }
        });

        btnImport.addActionListener(e -> {
            JFileChooser fc = new JFileChooser();
            if (fc.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
                List<Vehicle> vehicles = CsvManager.importVehicles(fc.getSelectedFile().getAbsolutePath());
                vehicles.forEach(lot::entry);
                refreshTable();
                updatePlacesLabel(lblPlaces);
                JOptionPane.showMessageDialog(this, "Importados: " + vehicles.size() + " vehículos.");
            }
        });

        refreshTable();
        setVisible(true);
    }

    private void showEntryDialog() {
        String[] tipos = {"Carro", "Moto"};
        int tipo = JOptionPane.showOptionDialog(this, "Tipo de vehículo:",
                "Entrada", 0, JOptionPane.QUESTION_MESSAGE, null, tipos, tipos[0]);
        if (tipo < 0) return;

        String placa  = JOptionPane.showInputDialog(this, "Placa:");
        String color  = JOptionPane.showInputDialog(this, "Color:");
        String marca  = JOptionPane.showInputDialog(this, "Marca:");
        if (placa == null || color == null || marca == null) return;

        Vehicle v;
        if (tipo == 0) {
            String np = JOptionPane.showInputDialog(this, "N° de puestos:");
            boolean elec = JOptionPane.showConfirmDialog(this, "¿Es eléctrico?") == JOptionPane.YES_OPTION;
            v = new Car(placa.toUpperCase(), color, marca, Integer.parseInt(np), elec);
        } else {
            boolean alto = JOptionPane.showConfirmDialog(this, "¿Alto cilindraje?") == JOptionPane.YES_OPTION;
            v = new Motorcycle(placa.toUpperCase(), color, marca, alto);
        }

        Ticket t = lot.entry(v);

        if (t != null && v instanceof Motorcycle moto) {
            String cascos = JOptionPane.showInputDialog(this, "¿Cuántos cascos desea guardar? (0 si ninguno)");
            int n = cascos != null ? Integer.parseInt(cascos) : 0;
            if (n > 0) {
                double extra = moto.helmetStored(n);
                JOptionPane.showMessageDialog(this, "Costo extra por cascos: $" + (int) extra);
            }
        }
    }

    private void refreshTable() {
        tableModel.setRowCount(0);
        for (Ticket t : lot.getTickets()) {
            String tipo = t.getVehicle() instanceof Motorcycle ? "Moto" : "Carro";
            tableModel.addRow(new Object[]{
                    t.getPlate(),
                    t.getDate(),
                    t.getEntryTime(),
                    t.getExitTime() != null ? t.getExitTime() : "En parqueadero",
                    t.getCost() > 0 ? "$" + (int) t.getCost() : "-",
                    tipo
            });
        }
    }

    private void updatePlacesLabel(JLabel lbl) {
        lbl.setText("  Puestos disponibles: " + lot.calculatePlaces() + "/" + lot.getTotalPlaces());
    }
}