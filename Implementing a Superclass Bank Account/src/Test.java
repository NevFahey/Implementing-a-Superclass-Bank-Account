// Main class to test BankAccount and CheckingAccount
public class Test {

	public static void main(String[] args) {
		// Create a new checking account
		// Plug in first name, last name, account ID, and interest rate
		CheckingAccount myAccount = new CheckingAccount("Damian", "Lillard", 1014, 1.5);
		
		
		
		// Deposit Example
		System.out.println("Depositing $100...");
		myAccount.deposit(100);			  // Adds $100 to bank account
		myAccount.displayAccount();		  // Prints account summary
		
		
		
		// Withdrawal example with no overdraft
		System.out.println("\nWithdrawing $60...");
		myAccount.withdrawal(60);   	  // Withdrawals $60 from bank account
		myAccount.displayAccount();		  // Prints account summary
		 
		
		
		// Withdrawal example with overdraft fee
		System.out.println("\nWithdrawing $75...");
		myAccount.processWithdrawal(75);  // Withdrawing too much causing an overdraft fee
		myAccount.displayAccount();		  // Prints account summary
		
		
	}

}
