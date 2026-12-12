package courseProject;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;


public class BankAcctGUI extends JFrame {
	
	private ArrayList<Customer> customers = new ArrayList<>();
	
	// Customer information fields
	private JTextField customerIDField = new JTextField(12);
	private JTextField ssnField = new JTextField(12);
	private JTextField firstNameField = new JTextField(12);
	private JTextField lastNameField = new JTextField(12);
	private JTextField streetField = new JTextField(12);
	private JTextField cityField = new JTextField(12);
	private JComboBox<String> stateBox = new JComboBox<>(
			new String[] {"LA", "MS", "AL", "TX", "FL", "GA"});
	private JTextField zipField = new JTextField(12);
	private JTextField phoneField = new JTextField(12);
	private JTextField accountNumberField = new JTextField(12);
	
	// Account type radio buttons
	private JRadioButton checkingButton = new JRadioButton("Checking");
	private JRadioButton savingsButton = new JRadioButton("Savings");
	
	// Transaction information fields
	private JTextField transactionDateField = new JTextField(12);
	private JTextField transactionAmountField = new JTextField(12);
	
	private JRadioButton depositButton = new JRadioButton("Deposit");
	private JRadioButton withrawalButton = new JRadioButton("Withdrawal");
	
	// GUI Buttons
	private JButton addCustomerButton = new JButton("Add New Customer and Account");
	
	private JButton displayButton = new JButton("Display Customer and Account Data");
	
	private JButton transactionButton = new JButton("Perform Transaction");
	
	private JButton clearButton = new JButton("Clear");
	
	// Status and transaction results
	private JLabel statusLabel = new JLabel("Ready.");
	
	private JLabel receiptLabel = new JLabel("Transaction information will appear here.");
	
	public BankAcctGUI() {
		
		setTitle("Bank Account Application");
		setSize(850, 750);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLocationRelativeTo(null);
		
		setLayout(new BorderLayout(10, 10));
		
		JLabel heading = new JLabel("BANK ACCOUNT MANAGEMENT SYSTEM", SwingConstants.CENTER);
		
		heading.setFont(new Font("Arial", Font.BOLD, 22));
		add(heading, BorderLayout.NORTH);
		
		JPanel mainPanel = new JPanel();
		mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
		
		// Customer information section
		JPanel customerPanel = new JPanel(new GridLayout(0, 4, 8, 8));
		customerPanel.setBorder(BorderFactory.createTitledBorder("Customer Information"));
		
		customerPanel.add(new JLabel("Customer ID:"));
		customerPanel.add(customerIDField);
		
		customerPanel.add(new JLabel("SSN:"));
		customerPanel.add(ssnField);
		
		customerPanel.add(new JLabel("First Name:"));
		customerPanel.add(firstNameField);
		
		customerPanel.add(new JLabel("Last Name"));
		customerPanel.add(lastNameField);
		
		customerPanel.add(new JLabel("Street:"));
		customerPanel.add(streetField);
		
		customerPanel.add(new JLabel("City:"));
		customerPanel.add(cityField);
		
		customerPanel.add(new JLabel("State:"));
		customerPanel.add(stateBox);
		
		customerPanel.add(new JLabel("ZIP Code:"));
		customerPanel.add(zipField);
		
		customerPanel.add(new JLabel("Phone:"));
		customerPanel.add(phoneField);
		
		customerPanel.add(new JLabel("Account Number:"));
		customerPanel.add(accountNumberField);
		
		// Account type section
		JPanel accountPanel = new JPanel();
		accountPanel.setBorder(BorderFactory.createTitledBorder("Account Type"));
		
		ButtonGroup accountGroup = new ButtonGroup();
		accountGroup.add(checkingButton);
		accountGroup.add(savingsButton);
		
		accountPanel.add(checkingButton);
		accountPanel.add(savingsButton);
		
		// Transaction section
		JPanel transactionPanel = new JPanel(new GridLayout(0, 2, 8, 8));
		transactionPanel.setBorder(BorderFactory.createTitledBorder("Transaction Information"));
		
		transactionPanel.add(new JLabel("Transaction Date (YYYY-MM-DD):"));
		transactionPanel.add(transactionDateField);
		
		transactionPanel.add(new JLabel("Transaction Amount:"));
		transactionPanel.add(transactionAmountField);
		
		transactionPanel.add(new JLabel("Transaction Type:"));
		
		JPanel transactionTypePanel = new JPanel();
		
		ButtonGroup transactionGroup = new ButtonGroup();
		transactionGroup.add(depositButton);
		transactionGroup.add(withrawalButton);
		
		transactionTypePanel.add(depositButton);
		transactionTypePanel.add(withrawalButton);
		
		transactionPanel.add(transactionTypePanel);
		
		// Application buttons
		JPanel buttonPanel = new JPanel(new GridLayout(2, 2, 8, 8));
		
		buttonPanel.add(addCustomerButton);
		buttonPanel.add(displayButton);
		buttonPanel.add(transactionButton);
		buttonPanel.add(clearButton);
		
		// Status section
		JPanel statusPanel = new JPanel(new GridLayout(0, 1, 5, 5));
		
		statusPanel.setBorder(BorderFactory.createTitledBorder("Status and Transaction Results"));
		
		statusPanel.add(statusLabel);
		statusPanel.add(receiptLabel);
		
		// Add sections to main panel
		mainPanel.add(customerPanel);
		mainPanel.add(accountPanel);
		mainPanel.add(transactionPanel);
		mainPanel.add(buttonPanel);
		mainPanel.add(statusPanel);
		
		add(mainPanel, BorderLayout.CENTER);
		
		setVisible(true);
	}
	
	public static void main(String[] args) {
		SwingUtilities.invokeLater(() -> {
			new BankAcctGUI();
		});
	}


}
