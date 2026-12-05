package exceptionpackage;

@SuppressWarnings("serial")
public class SyntaxError extends ClientError {

	public SyntaxError() {
		
	}

	public SyntaxError(String message) {
		super("SyntaxError -> " + message);
	}
}
