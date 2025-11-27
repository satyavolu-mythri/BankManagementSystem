package banking;

public class Savings extends BankAccount implements Transaction{

	public Savings(String accountNumber, String accountHolderName, double balance, String accountType) {
		super(accountNumber, accountHolderName, balance, accountType);
		
	}

	@Override
	public void deposit(double amount) {
		if(amount<=0) {
			System.out.println("Enter a valid amount to deposite");
			
		}else {
			balance+=amount;
			System.out.println("Deposit Successful. New balance: "+balance);
		}
		
	}

	@Override
	public void withdraw(double amount) throws InsufficientBalanceException {
		if(amount>balance) {
//			System.out.println("Insufficient funds");
			throw new InsufficientBalanceException("Insufficient funds");
		}else {
			balance-=amount;
			System.out.println("Withdrawl successful. New balance: "+balance);
			
		}
		
	}

}
