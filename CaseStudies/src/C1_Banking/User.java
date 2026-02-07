package C1_Banking;

public class User {
		private String name;
		private String accountNo;
		private long balance;
		public User(String name, String accountNo, long balance) {
			super();
			this.name = name;
			this.accountNo = accountNo;
			this.balance = balance;
		}
		public String getName() {
			return name;
		}
		public void setName(String name) {
			this.name = name;
		}
		public String getAccountNo() {
			return accountNo;
		}
		public void setAccountNo(String accountNo) {
			this.accountNo = accountNo;
		}
		public long getBalance() {
			return balance;
		}
		public void setBalance(long balance) {
			this.balance = balance;
		}
		
		
}
