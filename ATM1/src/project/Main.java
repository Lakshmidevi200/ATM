package project;

import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		BankService bank= new BankService();
		
		while(true) {
			System.out.println("\n1.Create Account ");
			System.out.println("2. Deposit");
			System.out.println("3. Withdraw");
			System.out.println("4. Check Balance");
			System.out.println("5. Display all Accounts");
			System.out.println("6. Exit");
			
			System.out.println("enter choice");
			int choice=sc.nextInt();
			
			
			try {
				switch(choice) {
				
				case 1:
					System.out.println("Account Number: ");
					int accNo=sc.nextInt();
					sc.nextLine();
					
					System.out.println("Holder Name: ");
					String name=sc.nextLine();
					
					System.out.println("Balance :");
					double bal= sc.nextDouble();
					
					bank.addAccount(new BankAccount(accNo, name, bal));
					System.out.println("Account created succesfully: ");
					break;
					
					
				case 2:
					
					System.out.println("Account Number: ");
				    accNo= sc.nextInt();
				    
				    System.out.println("Ammount to deposit: ");
				    double dep=sc.nextDouble();
				    
				    BankAccount acc= bank.findAccount(accNo);
				    acc.deposit(dep);
				    System.out.println("Amount deposited ");
				    break;
				    
				case 3:
					
					System.out.println("Account Number: ");
					accNo= sc.nextInt();
					
					System.out.println("Amount to withdraw");
					double with = sc.nextDouble();
					acc= bank.findAccount(accNo);
					acc.withdraw(with);
					System.out.println("Amount withdrawn");
					break;
					
				case 4:
					System.out.println("Amount Number");
				    accNo=sc.nextInt();					
				    acc=bank.findAccount(accNo);
				    System.out.println("Balance:"+ acc.getBalance());
				    break;
				 
				case 5:
					bank.displayAccounts();
				    break;
				
				case 6:
					System.out.println("Thank you ");
				System.exit(0);
				
				default:
					System.out.println("Invalid choice");
				
				}
				
			}catch(InsufficientBalanceException e) {
				System.out.println(e.getMessage());
			}catch(Exception e) {
				System.out.println("something went wrong");
			}
			}
		
		

	  }

  }



