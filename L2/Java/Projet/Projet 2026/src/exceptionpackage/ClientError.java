package exceptionpackage;

@SuppressWarnings("serial")
public class ClientError extends Exception {

	public ClientError() {
	}

	public ClientError(String message) {
		super("ClientError -> " + message);
	}
}
