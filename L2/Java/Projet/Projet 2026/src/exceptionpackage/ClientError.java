package exceptionpackage;

public class ClientError extends Exception {
	private static final long serialVersionUID = 1L;
	
	public ClientError() {
	}

	public ClientError(String message) {
		super("ClientError -> " + message);
	}
}
