package encryptionpackage;

public class Cesar implements Encryption {

	private final int key;
	private static final String ALPHABET = "abcdefghijklmnopqrstuvwxyz";

	public Cesar(String key) {
		//throw si key < 1
		this.key = Integer.parseInt(key);
	}

	@Override
	public String getCodeFromName(String name) {
		String code = "";
		name = name.toLowerCase();
		for(int i = 0 ; i < name.length() ; i++) {
			int charName = ALPHABET.indexOf(name.charAt(i));
			code += ALPHABET.charAt((charName + key) % ALPHABET.length());
		}
		return code;
	}

	@Override
	public String getNameFromCode(String code) {
		String name = "";
		code = code.toLowerCase();
		for(int i = 0 ; i < code.length(); i++) {
			int charCode = ALPHABET.indexOf(code.charAt(i));
			name += ALPHABET.charAt((charCode - key + ALPHABET.length()) % ALPHABET.length());
		}
		return name;
	}
}
