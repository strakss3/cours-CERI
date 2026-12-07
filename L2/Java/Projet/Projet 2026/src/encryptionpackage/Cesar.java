package encryptionpackage;

import java.util.regex.Pattern;
import exceptionpackage.ServerError;

/**Algorithme de chiffrement de César : chaque lettre du nom est décalée dans
 * l'alphabet d'un nombre fixe de positions en fonction de la clé.
 * Seule les lettres de A à Z sont pris en charge
 */
public class Cesar implements Encryption {

	private final int key;
	private static final String ALPHABET = "abcdefghijklmnopqrstuvwxyz";

	public Cesar(String key) throws ServerError {
		Pattern pattern = Pattern.compile("^([1-9]|1[0-9]|2[0-6])$");
		if(!pattern.matcher(key).find()) throw new ServerError("Encryption key should be a number between 1 and 26");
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
