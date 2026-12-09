import javax.swing.*;
import java.awt.*;

public class WarehouseGui extends JFrame{
  private final Warehouse warehouse;
  private final Vehichle[] vehicles;

  private final JTextArea warehouseDisplay = new JTextArea();
  private final JTextArea vehicleDisplay = new JTextArea();
  private final JTextArea eventLog = new JTextArea();

  private Dispatcher[] dispatchers;
  private boolean running = false;

  public WarehouseGui(Warehouse warehouse, Vehicle[] vehicles){
    this.warehouse = warehouse;
    this.vehicles = vehicles;

    setTitle("Warehouse Parcel Management System");
    setSize(1000,650);
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    setLayout(new BorderLayout(10,10));

    JLabel heading = new JLabel("WAREHOUSE PARCEL MANAGEMENT SYSTEM", SwingConstants.CENTER);
    heading.setFont(new Font("Arial", Font.BOLD,22));
    add(heading,BorderLayout.NORTH);

    warehouseDisplay.setEditable(false);
    vehicleDisplay.setEditable(false);
    eventLog.setEditable(false);

    JPanel center = new JPanel(new GridLayout(1,2,10,10));
    JPanel warehousePanel = new JPanel(new BorderLayout());
    warehousePanel.setBorder(BorderFactory.createTitledBorder("Warehouse Grid"));
    warehousePanel.add(new JScrollPanel(warehouseDisplay));

    JPanel VehiclePanel = new JPanel(new BorderLayout());
    vehiclePanel.setBorder(BorderFactor.createTitleBorder("Vehicle Loads"));
    vehiclePanel.add(new JScrollPane(vehicleDisplay));

    center.add(warehousePanel);
    center.add(vehiclePanel);

    add(center, BorderLayout.CENTER);
    JPanel bottom = new JPanel(new BorderLayout());
    eventLog.setRows(7);
    bottom.add(new JScrollPane(eventLog), BorderLayout.CENTER);

    JPanel buttons = new JPanel();
    JButton startButton = new JButton("Start");
    JButton cancelButton = new JButton("Cancel");
    JButton summaryButton = new JButton("Summary");

    buttons.add(startButton);
    buttons.add(cancelButton);
    buttons.add(summaryButton);

    bottom.add(buttons, BorderLayout.SOUTH);

    add(bottom,BorderLayout.SOUTH);
    
    startButton.addActionListener(e->startDispatchers());
    cancelButton.addActionListener(e->stopDispatchers());
    summaryButton.addActionListener(e->showSummary());

    refreshDisplay();

    setLocationRelativeTo(null);
    setVisible(true);
    
  }
}
