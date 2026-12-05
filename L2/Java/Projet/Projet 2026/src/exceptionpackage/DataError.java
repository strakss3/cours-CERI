package exceptionpackage;

@SuppressWarnings("serial")
public class DataError extends ClientError {

	public DataError() {
	}

	public DataError(String message) {
		super("DataError -> " +message);
	}
}
