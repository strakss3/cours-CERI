package exceptionpackage;

public class SyntaxError extends ClientError {
	private static final long serialVersionUID = 1L;
	
	public SyntaxError() {
		
	}

	public SyntaxError(String message) {
		super("SyntaxError -> " + message);
	}
}
