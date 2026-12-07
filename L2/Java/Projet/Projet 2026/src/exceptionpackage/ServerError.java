package exceptionpackage;

public class ServerError extends Exception {
	private static final long serialVersionUID = 1L;
	
	public ServerError() {
	}

	public ServerError(String message) {
		super("ServerError -> " + message);
	}
}
