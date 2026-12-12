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
	private JButton interestButton = new JButton("Apply Interest");
	private ButtonGroup accountGroup = new ButtonGroup();
	private ButtonGroup transactionGroup = new ButtonGroup();
	private JLabel statusLabel = new JLabel("Ready.");
	
	private JLabel receiptLabel = new JLabel("Transaction information will appear here.");
	
	public BankAcctGUI() {
		
		setTitle("Bank Account Application");
		setSize(850, 850);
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
		buttonPanel.add(interestButton);
		
		// Status section
		JPanel statusPanel = new JPanel(new BorderLayout(5, 5));
		
		statusPanel.setBorder(BorderFactory.createTitledBorder("Status and Transaction Results"));
		statusPanel.add(statusLabel, BorderLayout.NORTH);
		
		receiptLabel.setVerticalAlignment(SwingConstants.TOP);
		
		JScrollPane scrollPane = new JScrollPane(receiptLabel);
		
		scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
		
		scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
		
		scrollPane.setPreferredSize(new Dimension(800, 180));
		
		statusPanel.add(scrollPane, BorderLayout.CENTER);
		
		// Add sections to main panel
		mainPanel.add(customerPanel);
		mainPanel.add(accountPanel);
		mainPanel.add(transactionPanel);
		mainPanel.add(buttonPanel);
		mainPanel.add(statusPanel);
		
		add(mainPanel, BorderLayout.CENTER);
		
		// Button actions
		addCustomerButton.addActionListener(e -> addCustomer());
		displayButton.addActionListener(e -> displayCustomer());
		transactionButton.addActionListener(e -> performTransaction());
		clearButton.addActionListener(e -> clearFields());
		interestButton.addActionListener(e -> applyInterest());
		setVisible(true);
	}
	
	// Find an existing customer using the Customer ID field.
	private Customer findCustomer() {
		String id = customerIDField.getText().trim();
		for (Customer c : customers) {
			if (c.getCustomerID().equalsIgnoreCase(id)) return c;
		}
		throw new IllegalArgumentException("Customer not found. Enter an existing Customer ID.");
	}
	
	private void showError(Exception e) {
		statusLabel.setText("Error: " + e.getMessage());
		receiptLabel.setText("No operation completed.");
	}
	
	private void addCustomer() {
		try {
			Customer c = new Customer();
			c.setCustomerID(customerIDField.getText().trim());
			c.setSsn(ssnField.getText().trim());
			c.setFirstName(firstNameField.getText().trim());
			c.setLastName(lastNameField.getText().trim());
			c.setStreet(streetField.getText().trim());
			c.setCity(cityField.getText().trim());
			c.setState((String) stateBox.getSelectedItem());
			c.setZip(zipField.getText().trim());
			c.setPhone(phoneField.getText().trim());
			if (!checkingButton.isSelected() && !savingsButton.isSelected())
				throw new IllegalArgumentException("Select an account type.");
			Account a;
			if (checkingButton.isSelected()) {
				a = new CheckingAccount();
				a.setAccountType("CHK");
				a.setServiceFee(0.50);
				a.setInterestRate(2.0);
				a.setOverdraftFee(30.0);
			} else {
				a = new SavingsAccount();
				a.setAccountType("SAV");
				a.setServiceFee(0.25);
				a.setInterestRate(5.0);
				a.setOverdraftFee(0.0);
			}
			a.setAccountNumber(accountNumberField.getText().trim());
			for (Customer existing : customers) {
				if (existing.getCustomerID().equalsIgnoreCase(c.getCustomerID()))
					throw new IllegalArgumentException("Customer ID already exists.");
				if (existing.getAccount().getAccountNumber().equalsIgnoreCase(a.getAccountNumber()))
					throw new IllegalArgumentException("Account number already exists.");
			}
			c.setAccount(a);
			customers.add(c);
			statusLabel.setText("Customer and account added successfully.");
			receiptLabel.setText(String.format("Account: %s | Type: %s | Balance: $%,2f", 
					a.getAccountNumber(), a.getAccountType(), a.getBalance()));
		} catch (IllegalArgumentException e) { showError(e); }
	}
	
	private void displayCustomer() {
		try {
			Customer c = findCustomer();
			Account a = c.getAccount();
			customerIDField.setText(c.getCustomerID());
			ssnField.setText(c.getSsn());
			firstNameField.setText(c.getFirstName());
			lastNameField.setText(c.getLastName());
			streetField.setText(c.getStreet());
			cityField.setText(c.getCity());
			stateBox.setSelectedItem(c.getState());
			zipField.setText(c.getZip());
			phoneField.setText(c.getPhone());
			accountNumberField.setText(a.getAccountNumber());
			
			checkingButton.setSelected(a.getAccountType().equals("CHK"));
			savingsButton.setSelected(a.getAccountType().equals("SAV"));
			statusLabel.setText("Customer found successfully.");
			receiptLabel.setText(String.format("<html>Account: %s | Type: %s<br>Service Fee: $%.2f | Interest rate: %.2f%% | "
					+ "Overdraft fee: $%.2f<br>Balance: $%.2f<html>", a.getAccountNumber(), a.getAccountType(), a.getServiceFee(), 
					a.getInterestRate(), a.getOverdraftFee(), a.getBalance()));	
		} catch (IllegalArgumentException e) { showError(e); }
	}
	
	private void performTransaction() {
		try {
			Customer c = findCustomer();
			Account a = c.getAccount();
			if (!depositButton.isSelected() && !withrawalButton.isSelected())
				throw new IllegalArgumentException("Select Deposit or Withdrawal.");
			String type = depositButton.isSelected() ? "DEP" : "WTH";
			String date = transactionDateField.getText().trim();
			double amount;
			try { amount = Double.parseDouble(transactionAmountField.getText().trim()); }
			catch (NumberFormatException e ) { 
				throw new IllegalArgumentException("Enter a valid transaction amount.:"); }
			double startingBalance = a.getBalance();
			if (a instanceof CheckingAccount) {
				CheckingAccount checking = (CheckingAccount) a;
				checking.setTransactionDate(date);
				checking.setTransactionType(type);
				checking.setTransactionAmount(amount);
			} else {
				SavingsAccount savings = (SavingsAccount) a;
				savings.setTransactionDate(date);
				savings.setTransactionType(type);
				savings.setTransactionAmount(amount);
			}
			if (type.equals("DEP")) a.deposit();
			else a.withdrawal();
			double overdraft = 0.0;
			if (a instanceof CheckingAccount && type.equals("WTH") && amount + a.getServiceFee() > startingBalance)
				overdraft = a.getOverdraftFee();
			statusLabel.setText("Transaction completed successfully.");
			receiptLabel.setText(String.format("<html>Customer ID: %s | Account Number: %s | Account Type: %s<br>"
					+ "Transaction Date: %s | Transaction Type: %s | Amount: $%.2f<br>Service Fee: $%.2f | " + 
					"Overdraft Fee: $%.2f | Ending Balance: $%.2f<html>", c.getCustomerID(), a.getAccountNumber(),
					a.getAccountType(), date, type, amount, a.getServiceFee(), overdraft, a.getBalance()));
		} catch (IllegalArgumentException e) { showError(e); }
	}
	
	private void applyInterest() {
		try {
			Customer c = findCustomer();
			Account a = c.getAccount();
			
			double startingBalance = a.getBalance();
			double interest = startingBalance * (a.getInterestRate() / 100.0);
			double endingBalance = startingBalance + interest;
			
			java.text.DecimalFormat df = new java.text.DecimalFormat("0.00");
			
			String receipt = "<html>" + "Customer ID: " + c.getCustomerID() + "<br>Account Number: " +
			a.getAccountNumber() + "<br>Account Type: " + a.getAccountType() + "<br>Starting Balance: $" +
					df.format(startingBalance) + "<br>Interest Rate: " + df.format(a.getInterestRate()) + "%" +
			"<br>Interest Earned: $" + df.format(interest) + "<br>Ending Balance: $" + df.format(endingBalance) + "</html>";
			
			a.setBalance(endingBalance);
			
			statusLabel.setText("Interest applied successfully.");
			receiptLabel.setText(receipt);
			
		} catch (IllegalArgumentException e) { showError(e); }
	}
	
	private void clearFields() {
		JTextField[] fields = {customerIDField, ssnField, firstNameField, lastNameField, streetField, cityField,
				zipField, phoneField, accountNumberField, transactionDateField, transactionAmountField};
		for (JTextField field : fields) field.setText("");
		accountGroup.clearSelection();
		transactionGroup.clearSelection();
		stateBox.setSelectedIndex(0);
		statusLabel.setText("Ready.");
		receiptLabel.setText("Transaction information will appear here.");
		}
	
	public static void main(String[] args) {
		SwingUtilities.invokeLater(() -> {
			new BankAcctGUI();
		});
	}


}
