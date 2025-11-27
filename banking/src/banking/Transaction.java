package banking;

public interface Transaction {//only method declaration happens here in interface
	void deposit(double amount);
	void withdraw(double amount) throws InsufficientBalanceException;
}
