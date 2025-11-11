

public class CheckingAccount extends BankAccount {
	private static final double FEE = 0.15; // 15 cents fee per check

	public CheckingAccount(String name, double amount) {

		super(name, amount);

		// this one adds -10 to the accountnumbers
		String newAccountNumber = getAccountNumber() + "-10";
		setAccountNumber(newAccountNumber);
	}

	// override withdraw method
	@Override
	public boolean withdraw(double amount) {

		amount += FEE;

		return super.withdraw(amount);
	}
}
