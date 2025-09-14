// Subclass that extends BankAccount
public class CheckingAccount extends BankAccount {
	private double interestRate;
	
	
	
	// Constructor; Calls BankAccount constructor
	public CheckingAccount(String firstName, String lastName, int accountID, double interestRate) {
		super(firstName, lastName, accountID);
		// Initializing interest rate
		this.interestRate = interestRate;
	}

	
	
	// Processing a withdraw
	public void processWithdrawal(double amount) {
		double newBalance = getBalance() - amount;
		
		// Check to see if withdraw causes a overdraft fee
		if (newBalance < 0) {
			System.out.println("You have overdrafted! A $30 fee has been applied.");
		}
		
		// calling superclass withdraw method to update the balance
		super.withdrawal(amount);
		
		// If balance is now negative subtract $30 overdraft fee
		if (getBalance() < 0) {
			super.withdrawal(30);
		}
	}
	
	
	
	// Print account summary with interest rate
	public void displayAccount() {
		accountSummary();
		// Adding interest rate
		System.out.println("Interest Rate: " + interestRate + "%");
	}
	
}
