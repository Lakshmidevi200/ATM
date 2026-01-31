package project;



public class BankAccount {
	private int accountNumber;
	private String holderName;
	private double balance;
	
	public BankAccount(int accNo, String name, double bal){
		accountNumber=accNo;
		holderName=name;
		balance= bal;
	}
	//getters
	public int getAccountNumber() {
		return accountNumber;
	}
	
	public String getHolderName() {
		return holderName;
	}
	
	public double getBalance() {
		return balance;
	}
	
	//Deposit
	
	public void deposit(double amount) {
		balance+=amount;
	}
	
	//withdraw
	
	public void withdraw(double amount) throws InsufficientBalanceException{
		if(amount>balance) {
			throw new InsufficientBalanceException("Insufficient balance");
		}
		
		balance-=amount;
	}
	
}
