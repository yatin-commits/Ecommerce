package C1_Banking;

import java.util.Random;
import java.util.Scanner;

import javax.security.auth.login.AccountNotFoundException;

public class Main {

	Scanner sc = new Scanner(System.in);
	BankAccount b = new BankAccount();
	public static void main(String[] args) {
		
		Main m = new Main();
		
		int choice = -1;
		do
		{
			System.out.println("======== Enter Your Choice ======");
			System.out.println("1. Create Account");
			System.out.println("2. Deposite Money");
			System.out.println("3. Withdraw Money");
			System.out.println("4. Transfer Money");
			System.out.println("5. Check Balance");
			System.out.println("0. EXIT ");
			
			choice = m.sc.nextInt();
			m.sc.nextLine();
			switch(choice)
			{
			case 1:
			    m.createAccount(m.sc,m.b);
			    break;

			case 2:
			    try{
			        depositeMoney(m.sc,m.b);
			    }
			    catch(Exception e){
			        System.out.println(e.getMessage());
			    }
			    break;

			case 3:
			    try{
			        withdrawMoney(m.sc,m.b);
			    }
			    catch(Exception e){
			        System.out.println(e.getMessage());
			    }
			    break;

			case 4:
			    try{
			        transferMoney(m.sc,m.b);
			    }
			    catch(Exception e){
			        System.out.println(e.getMessage());
			    }
			    break;

			case 5:
			    checkBalance(m.sc,m.b);
			    break;

			case 0:
			    System.out.println("EXITING...");
			    break;
			}}while(choice!=0);
	}
	private static void transferMoney(Scanner sc,BankAccount b) throws InvalidAccountException , NegativeAmountException , InsufficientBalanceException {
		System.out.println("Enter your AccountNo.");
		String accNO1 = sc.nextLine();
		System.out.println("Enter your friend's AccountNo.");
		String accNO2 = sc.nextLine();
		User u1 = null;
		User u2 = null;
		for(int i=0;i<b.getAccounts().size();i++)
		{
			if(b.getAccounts().get(i).getAccountNo().equals(accNO1))
			{
				u1 = b.getAccounts().get(i);
			}
			if(b.getAccounts().get(i).getAccountNo().equals(accNO2))
			{
				u2 = b.getAccounts().get(i);
			}
		}
		if(u1==null)
		{
			throw new InvalidAccountException("Account Not Found");
		}
		if(u2==null)
		{
			throw new InvalidAccountException("Account Not Found");
		}
		System.out.println("Enter the amount to transfer :");
		int bal = sc.nextInt();
		if(bal<=0)
			throw new NegativeAmountException("Amount cannot be negative");
		
		if(u1.getBalance() < bal)
			throw new InsufficientBalanceException("Insufficient balance");
		u1.setBalance(u1.getBalance()-bal);
		u2.setBalance(u2.getBalance()+bal);
		System.out.println("Balance Transfered : ");
		
		
	}
	private static void checkBalance(Scanner sc,BankAccount b) {
		System.out.println("Enter the AccountNo.");
		String accNO = sc.nextLine();
		User u = null;
		for(int i=0;i<b.getAccounts().size();i++)
		{
			if(b.getAccounts().get(i).getAccountNo().equals(accNO))
			{
				u = b.getAccounts().get(i);
			}
		}
		if(u==null)
		{
			System.out.println("No Account Found");
			return;
		}
		System.out.println("Balance : "+u.getBalance());
	
		

		
	}
	private static void withdrawMoney(Scanner sc , BankAccount b) {
		System.out.println("Enter the AccountNo. to Deposite Money");
		String accNO = sc.nextLine();
		User u = null;
		for(int i=0;i<b.getAccounts().size();i++)
		{
			if(b.getAccounts().get(i).getAccountNo().equals(accNO))
			{
				u = b.getAccounts().get(i);
			}
		}
		if(u==null)
		{
			System.out.println("No Account Found");
			return;
		}
		
		long availableBalance = u.getBalance();
		System.out.println("Enter the amount to Withdraw:");
		int w = sc.nextInt();
		sc.nextLine();
		if(availableBalance<w)
		{
			System.out.println("Awaat me reh !");
			return; 
		}
		u.setBalance(u.getBalance()-w);
		System.out.println("Withdraw Successfully !, Updated Balance :"+u.getBalance());
		
		
	}
	private static void depositeMoney(Scanner sc,BankAccount b) {
		System.out.println("Enter the AccountNo. to Deposite Money");
		String accNO = sc.nextLine();
		User u = null;
		for(int i=0;i<b.getAccounts().size();i++)
		{
			if(b.getAccounts().get(i).getAccountNo().equals(accNO))
			{
				u = b.getAccounts().get(i);
			}
		}
		if(u==null)
		{
			System.out.println("No Account Found");
			return;
		}
		
		System.out.println("Enter the Amount to deposite");
		int amount = sc.nextInt();
		u.setBalance(u.getBalance()+amount);
		System.out.println("Deposited Successfully !, Updated Balance :"+u.getBalance());
	}
	private static void createAccount(Scanner sc,BankAccount b) {
		System.out.println("Enter the name of the user :");
		String name = sc.nextLine();
		Random r = new Random();
		String accountNo = name + r.nextInt(1000);
		
		User u = new User(name , accountNo,0);
		b.getAccounts().add(u);
		System.out.println("Accounts Created Successfully !");
		System.out.println("Account NO: "+ accountNo);
		System.out.println("Balance : "+ 0);
	}
}
