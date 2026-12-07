package exceptionpackage;

public class DataError extends ClientError {
	private static final long serialVersionUID = 1L;
	
	public DataError() {
	}

	public DataError(String message) {
		super("DataError -> " +message);
	}
}
