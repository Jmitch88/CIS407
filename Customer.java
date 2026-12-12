package courseProject;

public class Customer {
	
	private String customerID;
	private String ssn;
	private String lastName;
	private String firstName;
	private String street;
	private String city;
	private String state;
	private String zip;
	private String phone;
	private Account account;
	private String accountNumber;
	
	public String getCustomerID() {
		return customerID;
	}
	
	public void setCustomerID(String customerID) {
		
		if(customerID == null || customerID.isBlank() 
				|| customerID.length() > 5) {
			throw new IllegalArgumentException("Customer ID must be 1-5 characters.");
		}
		this.customerID = customerID;
	}
	
	public String getSsn() {
		return ssn;
	}
	
	public void setSsn(String ssn) {
		
		if(!ssn.matches("\\d{9}")) {
			throw new IllegalArgumentException("SSN must be exactly 9 digits.");
		}
		this.ssn = ssn;
	}
	
	public String getLastName() {
		return lastName;
	}
	
	public void setLastName(String lastName) {
		
		if(lastName == null || 
				lastName.isBlank() ||
				lastName.length() > 20) {
			throw new IllegalArgumentException("Last name must be 1-20 characters.");
		}
		this.lastName = lastName;
	}
	
	public String getFirstName() {
		return firstName;
	}
	
	public void setFirstName(String firstName) {
		
		if(firstName == null || 
				firstName.isBlank() ||
				firstName.length() > 15) {
			throw new IllegalArgumentException("First name must be 1-15 characters.");
		}
		this.firstName = firstName;
	}
	
	public String getStreet() {
		return street;
	}
	
	public void setStreet(String street) {

		if(street == null || 
				street.isBlank() ||
				street.length() > 20) {
			throw new IllegalArgumentException("Street must be 1-20 characters.");
		}
		this.street = street;
	}
	
	public String getCity() {
		return city;
	}
	
	public void setCity(String city) {
		
		if(city == null ||
				city.isBlank() ||
				city.length() > 20) {
			throw new IllegalArgumentException("City must be 1-20 characters.");
		}
		this.city = city;
	}
	
	public String getState() {
		return state;
	}
	
	public void setState(String state) {
		
		if(state == null || 
				state.isBlank() ||
				state.length() != 2) {
			throw new IllegalArgumentException("State must be exactly 2 characters.");
		}
		this.state = state.toUpperCase();
	}
	
	public String getZip() {
		return zip;
	}
	
	public void setZip(String zip) {
		
		if(!zip.matches("\\d{5}")) {
			throw new IllegalArgumentException("Zip must be exactly 5 digits.");
		}
		this.zip = zip;
	}
	
	public String getPhone() {
		return phone;
	}
	
	public void setPhone(String phone) {
		
		if(!phone.matches("\\d{10}")) {
			throw new IllegalArgumentException("Phone must be exactly 10 digits.");
		}
		this.phone = phone;
	}
	
	public Account getAccount() {
		return account;
	}
	
	public void setAccount(Account account) {
		this.account = account;
	}
	
	public String getAccountNumber() {
		return accountNumber;
	}
	
	public void setAccountNumber(String accountNumber) {
		if(!accountNumber.matches("\\d{5}")) {
			throw new IllegalArgumentException("Account number be exactly 5 digits.");
		}
		this.accountNumber = accountNumber;
	}
	
	
	@Override
	public String toString() {
		return String.format("%-5s %-15s %-15s %-20s %-20s %-5s %-8s %-12s %-9s", 
				customerID,
				firstName,
				lastName,
				street, 
				city, 
				state,
				zip,
				phone,
				ssn);
	}

}
