package encryptionpackage;

@FunctionalInterface
public interface EncryptionCreator {
	public Encryption create(String key);
}
