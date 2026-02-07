package C1_Banking;

public class InsufficientBalanceException extends Exception {
	
	public InsufficientBalanceException(String msg)
	{
		super(msg);
	}

}
