import java.util.ArrayList;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;

public class Program extends JFrame {
	private ArrayList<Vehicle> vehicleList;
	private JTable vehicleTable;
	private DefaultTableModel tableModel;
	private JTextArea outputArea;

	public Program() {
		// Initialize the vehicle list
		vehicleList = new ArrayList<Vehicle>();
		
		// Create sample vehicles
		Vehicle c1 = new Car();
		c1.setYear(2020);
		c1.setBrand("Toyota");
		
		Vehicle m1 = new Motorcycle();
		m1.setYear(2020);
		m1.setBrand("Yamaha");
		
		Vehicle v1 = new Vehicle();
		v1.setYear(2020);
		v1.setBrand("Bike");
		
		Vehicle b1 = new Bicycle();
		b1.setYear(2020);
		b1.setBrand("Trinx");
		
		vehicleList.add(c1);
		vehicleList.add(m1);
		vehicleList.add(v1);
		vehicleList.add(b1);
		
		// Setup GUI
		setupGUI();
	}
	
	private void setupGUI() {
		setTitle("Vehicle Management System");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setSize(800, 600);
		setLocationRelativeTo(null);
		
		// Main panel with BorderLayout
		JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
		mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
		
		// Title label
		JLabel titleLabel = new JLabel("Vehicle Management System", JLabel.CENTER);
		titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
		mainPanel.add(titleLabel, BorderLayout.NORTH);
		
		// Create table
		String[] columnNames = {"Type", "Brand", "Year"};
		tableModel = new DefaultTableModel(columnNames, 0) {
			@Override
			public boolean isCellEditable(int row, int column) {
				return false;
			}
		};
		vehicleTable = new JTable(tableModel);
		vehicleTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
		vehicleTable.setRowHeight(25);
		
		// Populate table
		updateTable();
		
		JScrollPane tableScrollPane = new JScrollPane(vehicleTable);
		tableScrollPane.setPreferredSize(new Dimension(750, 250));
		
		// Output area
		outputArea = new JTextArea(10, 60);
		outputArea.setEditable(false);
		outputArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
		JScrollPane outputScrollPane = new JScrollPane(outputArea);
		outputScrollPane.setBorder(BorderFactory.createTitledBorder("Output"));
		
		// Split pane for table and output
		JSplitPane splitPane = new JSplitPane(JSplitPane.VERTICAL_SPLIT, 
											   tableScrollPane, outputScrollPane);
		splitPane.setResizeWeight(0.5);
		mainPanel.add(splitPane, BorderLayout.CENTER);
		
		// Button panel
		JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
		
		JButton startSelectedButton = new JButton("Start Selected Vehicle");
		JButton showAllInfoButton = new JButton("Show All Vehicle Info");
		JButton startAllButton = new JButton("Start All Vehicles");
		JButton clearOutputButton = new JButton("Clear Output");
		
		// Button actions
		startSelectedButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				startSelectedVehicle();
			}
		});
		
		showAllInfoButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				showAllVehicleInfo();
			}
		});
		
		startAllButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				startAllVehicles();
			}
		});
		
		clearOutputButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				outputArea.setText("");
			}
		});
		
		buttonPanel.add(startSelectedButton);
		buttonPanel.add(showAllInfoButton);
		buttonPanel.add(startAllButton);
		buttonPanel.add(clearOutputButton);
		
		mainPanel.add(buttonPanel, BorderLayout.SOUTH);
		
		add(mainPanel);
	}
	
	private void updateTable() {
		tableModel.setRowCount(0);
		for (Vehicle v : vehicleList) {
			String type = v.getClass().getSimpleName();
			tableModel.addRow(new Object[]{type, v.getBrand(), v.getYear()});
		}
	}
	
	private void startSelectedVehicle() {
		int selectedRow = vehicleTable.getSelectedRow();
		if (selectedRow >= 0) {
			Vehicle v = vehicleList.get(selectedRow);
			String output = getVehicleStartMessage(v);
			outputArea.append(output + "\n");
		} else {
			JOptionPane.showMessageDialog(this, 
				"Please select a vehicle from the table.", 
				"No Selection", 
				JOptionPane.WARNING_MESSAGE);
		}
	}
	
	private void showAllVehicleInfo() {
		outputArea.setText("");
		for (Vehicle v : vehicleList) {
			String info = "Brand: " + v.getBrand() + ", Year: " + v.getYear() + "\n";
			String startMsg = getVehicleStartMessage(v) + "\n";
			outputArea.append(info);
			outputArea.append(startMsg);
			outputArea.append("---\n");
		}
	}
	
	private void startAllVehicles() {
		outputArea.setText("");
		for (Vehicle v : vehicleList) {
			String output = getVehicleStartMessage(v);
			outputArea.append(output + "\n");
		}
	}
	
	private String getVehicleStartMessage(Vehicle v) {
		// Simulate the start method output
		if (v instanceof Car) {
			return "Car started.";
		} else if (v instanceof Motorcycle) {
			return "Motorcycle started.";
		} else if (v instanceof Bicycle) {
			return "Bicycle started.";
		} else {
			return "Vehicle started.";
		}
	}

	public static void main(String[] args) {
		// Use SwingUtilities to ensure GUI is created on Event Dispatch Thread
		SwingUtilities.invokeLater(new Runnable() {
			public void run() {
				Program frame = new Program();
				frame.setVisible(true);
			}
		});
	}
}
