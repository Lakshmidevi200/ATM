package project;

public class InsufficientBalanceException extends Exception {

    /**
	 * 
	 */
	private static final long serialVersionUID = 3409267367403002207L;

	public InsufficientBalanceException(String message) {
        super(message);
    }
}
