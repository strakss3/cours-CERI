package exceptionpackage;

@SuppressWarnings("serial")
public class LoginError extends ClientError {

	public LoginError() {
	}

	public LoginError(String message) {
		super("LoginError -> " + message);
	}
}
