package C1_Banking;

import java.util.ArrayList;
import java.util.List;

public class BankAccount {
	
	List<User>accounts = new ArrayList<>();

	public List<User> getAccounts() {
		return accounts;
	}

	
	public void setAccounts(List<User> accounts) {
		this.accounts = accounts;
	}

	public BankAccount(List<User> accounts) {
		super();
		this.accounts = accounts;
	}
	public BankAccount() {
	}
	
	

}
