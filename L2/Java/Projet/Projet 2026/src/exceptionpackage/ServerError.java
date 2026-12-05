package exceptionpackage;

@SuppressWarnings("serial")
public class ServerError extends Exception {

	public ServerError() {
	}

	public ServerError(String message) {
		super("ServerError -> " + message);
	}
}
