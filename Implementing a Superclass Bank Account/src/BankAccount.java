// Superclass
public class BankAccount {
	private String firstName; // Bank Account holder's first name
	private String lastName;  // Bank Account holder's last name
	private int accountID;    // Bank Account's ID
	private double balance;   // Bank Account balance
	
	
	
	// Constructor; Balance will start at zero
	public BankAccount(String firstName, String lastName, int accountID) {
		this.firstName = firstName;
		this.lastName = lastName;
		this.accountID = accountID;
		this.balance = 0.0;
	}
	
	
	
	// Deposit
	public void deposit(double amount) {
		balance += amount;
	}
	
	
	
	// Withdrawal
	public void withdrawal(double amount) {
		balance -= amount;
	}
	

	
	// Getter and Setter for firstName
	public String getFirstName() { return firstName; }
	public void setFirstName(String firstName) { this.firstName = firstName; }
	
	
	// Getter and Setter for lastName
	public String getLastName() { return lastName; }
	public void setLastName(String lastName) { this.lastName = lastName; }

	
	// Getter and Setter for accountID
	public int getAccountID() { return accountID; }
	public void setAccountID(int accountID) { this.accountID = accountID; }


	// Getter to return the balance
	public double getBalance() { return balance; }
	
	
	
	// Method to print all the bank account information
	public void accountSummary() {
		System.out.println("Account Summary:");
		System.out.println("Name: " + firstName + " " + lastName);
		System.out.println("Account ID: " + accountID);
		System.out.println("Balance: $" + balance);
	}

}
