
public class SavingsAccount extends BankAccount {
	private double rate = 0.025; // this is the interest of 2.5%
	private int savingsNumber;
	private String accountNumber;

	public SavingsAccount(String name, double amount) {
		super(name, amount);
		savingsNumber = 0;
		accountNumber = super.getAccountNumber() + "-" + savingsNumber;
	}

	public SavingsAccount(SavingsAccount oldAccount, double amount) {
		super(oldAccount, amount);
		savingsNumber = oldAccount.savingsNumber + 1;
		accountNumber = super.getAccountNumber() + "-" + savingsNumber;
	}

	public void postInterest() {
		double interest = getBalance() * (rate / 12);
		deposit(interest);
	}

	// override for get account nuber
	@Override
	public String getAccountNumber() {
		return accountNumber;
	}
}
