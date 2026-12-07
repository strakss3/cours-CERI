package exceptionpackage;

public class LoginError extends ClientError {
	private static final long serialVersionUID = 1L;
	
	public LoginError() {
	}

	public LoginError(String message) {
		super("LoginError -> " + message);
	}
}
