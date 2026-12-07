package encryptionpackage;

import exceptionpackage.ServerError;

@FunctionalInterface
public interface EncryptionCreator {
	public Encryption create(String key) throws ServerError;
}
