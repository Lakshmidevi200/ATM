package project;
import java.util.ArrayList;
public class BankService {
	private ArrayList<BankAccount> accounts= new ArrayList<>();
	
	public void addAccount(BankAccount account) {
		accounts.add(account);
	}
	
	public BankAccount findAccount(int accNo) {
		for(BankAccount acc:accounts) {
			if(acc.getAccountNumber()==accNo) {
				return acc;
			}
		}
		return null;
	}
	
	public void displayAccounts() {
		for(BankAccount acc: accounts) {
			System.out.println(
					acc.getAccountNumber()+" | " +
					acc.getHolderName() + "| " +
					acc.getBalance()
					);
		}
	}
	
}