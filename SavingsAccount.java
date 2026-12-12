package courseProject;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public class SavingsAccount extends Account {
	
	private String transactionDate;
	private String transactionType;
	private double transactionAmount;
	
	public String getTransactionDate() {
		return transactionDate;
	}
	
	public void setTransactionDate(String transactionDate) {
		if(transactionDate == null || 
				transactionDate.isBlank()) {
			throw new IllegalArgumentException("Transaction Date is required.");
		}
		
		try {
			LocalDate.parse(transactionDate);
		} catch (DateTimeParseException e) {
			throw new IllegalArgumentException("Invalid date. Enter a valid date (YYYY-MM-DD).");
		}
		
		this.transactionDate = transactionDate; 
	}
		
		public String getTransactionType() {
			return transactionType;
		}
		
		public void setTransactionType(String transactionType) {
			if(transactionType == null || (!transactionType.equalsIgnoreCase("DEP") && 
					!transactionType.equalsIgnoreCase("WTH"))) {
				
				throw new IllegalArgumentException("Transaction Type must be DEP or WTH.");
			}
			
			this.transactionType = transactionType.toUpperCase();
		}
		
		public double getTransactionAmount() {
			return transactionAmount;
		}
		
		public void setTransactionAmount(double transactionAmount) {
			if(!Double.isFinite(transactionAmount) || transactionAmount <= 0) {
				
				throw new IllegalArgumentException("Transaction Amount must be greater than zero.");
			}
			
			this.transactionAmount = transactionAmount;
		}
		
		@Override
		public void deposit() {
			double newBalance = getBalance() + getTransactionAmount() - getServiceFee();
			
			setBalance(newBalance);
	}
		
		@Override
		public void withdrawal() {
			
			double withdrawalTotal = getTransactionAmount() + getServiceFee();
			if(withdrawalTotal > getBalance()) {
				
				throw new IllegalArgumentException("Insufficient funds. Savings balance cannot be negative.");
			}
			
			setBalance(getBalance() - withdrawalTotal);
		}
		
		@Override
		public double balance() {
			return getBalance();
		}

}
