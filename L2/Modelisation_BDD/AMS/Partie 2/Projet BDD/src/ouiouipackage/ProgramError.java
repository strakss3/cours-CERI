package ouiouipackage;

public class ProgramError extends Exception {

	public ProgramError() {
		super();
	}

	public ProgramError(String message) {
		super("ProgramError -> " + message);
	}
}
