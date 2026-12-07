package encryptionpackage;

import java.util.regex.Pattern;
import exceptionpackage.ServerError;

public class Vigenere implements Encryption {

	private final String key;
	private static final String ALPHABET = "abcdefghijklmnopqrstuvwxyz";

	public Vigenere(String key) throws ServerError {
		Pattern pattern = Pattern.compile("^[a-z]+$");
		if(!pattern.matcher(key).find()) throw new ServerError("Encryption key should contains lowercase letters from a to z");
		this.key = key;
	}

	@Override
	public String getCodeFromName(String name) {
		String code = "";
		int indexKey = 0;
		name = name.toLowerCase();
		for(int i = 0 ; i < name.length() ; i++) {
			int charKey = ALPHABET.indexOf(key.charAt(indexKey));
			int charName = ALPHABET.indexOf(name.charAt(i));
			code += ALPHABET.charAt((charName + charKey) % ALPHABET.length());
			indexKey = ++indexKey % key.length();
		}
		return code;
	}

	@Override
	public String getNameFromCode(String code) {
		String name = "";
		int indexKey = 0;
		code = code.toLowerCase();
		for(int i = 0 ; i < code.length(); i++) {
			int charKey = ALPHABET.indexOf(key.charAt(indexKey));
			int charCode = ALPHABET.indexOf(code.charAt(i));
			name += ALPHABET.charAt((charCode - charKey + ALPHABET.length()) % ALPHABET.length());
			indexKey = ++indexKey % key.length();
		}
		return name;
	}
}