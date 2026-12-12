package courseProject;

public abstract class Account implements AccountInterface {
	
	private String accountNumber;
	private String accountType;
	private double serviceFee;
	private double interestRate;
	private double overdraftFee;
	private double balance;
	
	public Account() {
		balance = 0.0;
	}
	
	public String getAccountNumber() {
		return accountNumber;
	}
	
	public void setAccountNumber(String accountNumber) {
		
		if(accountNumber == null || accountNumber.isBlank() 
				|| accountNumber.length() > 5) {
			
			throw new IllegalArgumentException("Account Number must be 1-5 characters.");
		}
		
		this.accountNumber = accountNumber;
		
		}
		
		public String getAccountType() {
			return accountType;
		}
		
		public void setAccountType(String accountType) {
			if(!accountType.equalsIgnoreCase("CHK") 
					&& !accountType.equalsIgnoreCase("SAV")) {
				
				throw new IllegalArgumentException("Account Type must be CHK or SAV.");
				}
			
			this.accountType = accountType.toUpperCase();
			}
		
		public double getServiceFee() {
			return serviceFee;
		}
		
		public void setServiceFee(double serviceFee) {
			
			if(serviceFee < 0 || serviceFee > 10) {
				throw new IllegalArgumentException("Service Fee must be between 0 and 10.");
			}
			
			this.serviceFee = serviceFee;
		}
		
		public double getInterestRate() {
			return interestRate;
		}
		
		public void setInterestRate(double interestRate) {
			
			if(interestRate < 0 || interestRate > 10) {
				throw new IllegalArgumentException("Interest Rate must be between 0 and 10.");
			}
			
			this.interestRate = interestRate;
		}
		
		public double getOverdraftFee() {
			return overdraftFee;
		}
		
		public void setOverdraftFee(double overdraftFee) {
			this.overdraftFee = overdraftFee;
		}
		
		public double getBalance() {
			return balance;
		}
		
		public void setBalance(double balance) {
			this.balance = balance;
		}
		
		@Override
		public String toString() {
			return String.format("%-5s %-3s %-8.2f %-8.2f %-8.2f %-8.2f", 
					accountNumber,
					accountType,
					serviceFee,
					interestRate,
					overdraftFee,
					balance);
		
	}
		
		@Override
		public abstract void deposit();
		
		@Override
		public abstract void withdrawal();
		
		@Override
		public abstract double balance();
		
	
}
