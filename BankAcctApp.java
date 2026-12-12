package courseProject;

import java.util.ArrayList;
import java.time.LocalDate;

public class BankAcctApp {
	
	public static void main(String[] args) {
		ArrayList<Customer> customers = new ArrayList<>();
		
		String choice = "Y";
		while(choice.equalsIgnoreCase("Y")) {
			
			Customer customer = new Customer();
			Account account = null;
			
			boolean valid;
			
			valid = false;
			while (!valid) {
				try {
					
					customer.setCustomerID(DataEntry.getString("Customer ID: "));
					valid = true;
				} catch (Exception e) {
					System.out.println(e.getMessage());
				}
			}
			
			valid = false;
			while (!valid) {
				try {
					customer.setSsn(DataEntry.getString("SSN (9 digits): "));
					valid = true;
				} catch (Exception e) {
					System.out.println(e.getMessage());
				}
			}
			
			valid = false;
			while (!valid) {
				try {
					customer.setFirstName(DataEntry.getString("First Name: "));
					valid = true;
				} catch (Exception e) {
					System.out.println(e.getMessage());
				}
			}
			
			valid = false;
			while (!valid) {
				try {
					customer.setLastName(DataEntry.getString("Last Name: "));
					valid = true;
				} catch (Exception e) {
					System.out.println(e.getMessage());
				}
			}
			
			valid = false;
			while (!valid) {
				try {
					customer.setStreet(DataEntry.getString("Street: "));
					valid = true;
				} catch (Exception e) {
					System.out.println(e.getMessage());
				}
			}
			
			valid = false;
			while (!valid) {
				try {
					customer.setCity(DataEntry.getString("City: "));
					valid = true;
				} catch (Exception e) {
					System.out.println(e.getMessage());
				}
			}
			
			valid = false;
			while (!valid) {
				try {
					customer.setState(DataEntry.getString("State (2 letters): "));
					valid = true;
				} catch (Exception e) {
					System.out.println(e.getMessage());
				}
			}
			
			valid = false;
			while (!valid) {
				try {
					customer.setZip(DataEntry.getString("Zip (5 digits): "));
					valid = true;
				} catch (Exception e) {
					System.out.println(e.getMessage());
				}
			}
			
			valid = false;
			while (!valid) {
				try {
					customer.setPhone(DataEntry.getString("Phone (10 digits): "));
					valid = true;
				} catch (Exception e) {
					System.out.println(e.getMessage());
				}
			}
			
			String accountType = "";
			
			while (true) {
				
				accountType = DataEntry.getString("Account type (CHK/SAV): ");
			
				
				if (accountType.equalsIgnoreCase("CHK") || accountType.equalsIgnoreCase("SAV")) {
					break;
				}
				
				System.out.println("Account Type must be CHK or SAV.");
				
			}
			
			if (accountType.equalsIgnoreCase("CHK")) {
				account = new CheckingAccount();
				
				account.setAccountType("CHK");
				account.setServiceFee(0.50);
				account.setInterestRate(2.0);
				account.setOverdraftFee(30.00);
				
			} else {
				account = new SavingsAccount();
				
				account.setAccountType("SAV");
				account.setServiceFee(0.25);
				account.setInterestRate(5.0);
				account.setOverdraftFee(0.0);
			}
			
			while (!valid) {
				try {
					account.setAccountNumber(DataEntry.getString("Account Number (1-5 characters.): "));
					valid = true;
				} catch (Exception e) {
					System.out.println(e.getMessage());
				}
			}
			
			
			customer.setAccount(account);
			customers.add(customer);
			choice = DataEntry.getString("\nAdd another customer? (Y/N): ", 1);
			
		}
		
		
	
		while (true) {
			
			System.out.println("\nCUSTOMERS AVAILABLE FOR TRANSCATIONS");
			System.out.println("-------------------------------------------------");
			
			for (Customer c : customers) {
				Account a = c.getAccount();
				
				System.out.println("Customer ID: " + c.getCustomerID() + " | Name: " + 
				c.getFirstName() + " " + c.getLastName() + " | Account Number: " + a.getAccountNumber() + 
				" | Account Type: " + a.getAccountType());
				
			}
			
			Customer customer = null;
			
			while (customer == null) {
				String selectedID = DataEntry.getString("\nEnter Customer ID: ");
				for (Customer c : customers) {
					if (c.getCustomerID().equalsIgnoreCase(selectedID)) {
						customer = c;
						break;
					}
				}
				
				if (customer == null) {
					System.out.println("Customer not found. Please try again.");
				}
			}
			
			Account account = customer.getAccount();
			
			System.out.println("\nSELECTED CUSTOMER");
			System.out.println("Customer: " + customer.getFirstName() + " " + customer.getLastName());
			System.out.println("Account Number: " + account.getAccountNumber());
			System.out.println("Account Type: " + account.getAccountType());
			System.out.printf("Current Balance: $%.2f%n", account.getBalance());
			
			System.out.println("\nTRANSACTIONS FOR CUSTOMER: " + customer.getCustomerID());
			
			
			while (true) {
				
				boolean transactionValid = false;
				
			
				
				while (!transactionValid) {
					try {
						String date = LocalDate.now().toString();
						String type = DataEntry.getString("Transaction Type (DEP/WTH): ");
						double amount = DataEntry.getDouble("Transaction Amount: ");
						
						if (account instanceof CheckingAccount) {
							CheckingAccount checking = (CheckingAccount) account;
							
							checking.setTransactionDate(date);
							checking.setTransactionType(type);
							checking.setTransactionAmount(amount);
							
						} else if (account instanceof SavingsAccount) {
							
							SavingsAccount savings = (SavingsAccount) account;
							
							savings.setTransactionDate(date);
							savings.setTransactionType(type);
							savings.setTransactionAmount(amount);
						}
						
						double startingBalance = account.getBalance();
						
						if(type.equalsIgnoreCase("DEP")) {
							account.deposit();
						} else if (type.equalsIgnoreCase("WTH")) {
							account.withdrawal();
							
						}
						
						double serviceCharge = account.getServiceFee();
						double overdraftCharge = 0.00;
				
						
						if (account instanceof CheckingAccount && type.equalsIgnoreCase("WTH") &&
								amount + serviceCharge > startingBalance) {
							overdraftCharge = account.getOverdraftFee();
						}
						
		
						
						System.out.println("\nTRANSACTION RECEIPT");
						System.out.println("------------------------------------");
						
						System.out.println("Customer ID: " + customer.getCustomerID());
						System.out.println("Account Number: " + account.getAccountNumber());
						System.out.println("Account Type: " + account.getAccountType());
						System.out.println("Transaction Date: " + date);
						System.out.printf("Transaction Amount: $%.2f%n", amount);
						System.out.printf("Service Fee: $%.2f%n", serviceCharge);
						System.out.printf("Overdraft Fee: $%.2f%n", overdraftCharge);
						System.out.printf("Ending Balance: $%.2f%n", account.getBalance());
						
						System.out.println("--------------------------------------");
						
						transactionValid = true;
						
					} catch (Exception e) {
						System.out.println(e.getMessage());
						System.out.println("Please enter the transaction again.");
					}
				}
					
					String anotherTransaction;
					
					do {
						anotherTransaction = DataEntry.getString("\nWould you like to make another transaction? (Y/N): ", 1);
						
						if (!anotherTransaction.equalsIgnoreCase("Y") && 
								!anotherTransaction.equalsIgnoreCase("N")) {
							System.out.println("Please enter Y or N.");
						}
						
					} while (!anotherTransaction.equalsIgnoreCase("Y") && !anotherTransaction.equalsIgnoreCase("N"));
					
					if (anotherTransaction.equalsIgnoreCase("N")) {
						System.out.println("Finishing transactions for this customer...");
						break;
					}
		
				}
				
				
				double interestEarned = account.getBalance() * (account.getInterestRate() / 100);
				account.setBalance(account.getBalance() + interestEarned);
				
				System.out.println("\nFINAL TRANSACTION RECEIPT");
				System.out.println("---------------------------------------");
				System.out.println("Customer ID: " + customer.getCustomerID());
				System.out.println("Customer: " + customer.getFirstName() + " " + customer.getLastName());
				System.out.println("Account Number: " + account.getAccountNumber());
				System.out.println("AccountType: " + account.getAccountType());
				System.out.printf("Interest Earned: $%.2f%n", interestEarned);
				System.out.printf("Ending Balance: $%.2f%n", account.getBalance());
				System.out.println("---------------------------------------");
			
		
		

		System.out.println("\nCUSTOMER ACCOUNT LIST");
		
		System.out.println("---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------");
		
		System.out.printf("%-5s %-12s %-12s %-20s %-20s %-5s %-8s %-12s %-9s %-8s %-5s %-10s %-10s %-10s %-10s%n",
				"ID",
				"FIRST",
				"LAST",
				"STREET",
				"CITY",
				"ST",
				"ZIP",
				"PHONE",
				"SSN",
				"ACCT",
				"TYPE",
				"SVCFEE",
				"RATE",
				"ODFEE",
				"BAL");
		
		System.out.println("---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------");
		
		for (Customer listedcustomer : customers) {
			Account acct = listedcustomer.getAccount();
			
			System.out.printf("%-5s %-12s %-12s %-20s %-20s %-5s %-8s %-12s %-9s %-8s %-5s %-10.2f %-10.2f %-10.2f %-10.2f%n",
					customer.getCustomerID(),
					customer.getFirstName(),
					customer.getLastName(),
					customer.getStreet(),
					customer.getCity(),
					customer.getState(),
					customer.getZip(),
					customer.getPhone(),
					customer.getSsn(),
					acct.getAccountNumber(),
					acct.getAccountType(),
					acct.getServiceFee(),
					acct.getInterestRate(),
					acct.getOverdraftFee(),
					acct.getBalance());
		}
			}
		}
	}



	
