package encryptionpackage;

import java.util.regex.Pattern;
import exceptionpackage.ServerError;

/**Algorithme de chiffrement de Vigenère : chaque lettre du nom est décalée dans
 * l'alphabet d'un nombre selon les lettre d'une clé de chiffrement.
 * Seule les lettres de A à Z sont pris en charge.
 */
public class Vigenere implements Encryption {

	/**Clé de chiffrement avec des lettres 
	 * comprisent entre a et z (minuscule)
	 */
	private final String key;
	/**Alphabet pour appliquer le décalage
	 */
	private static final String ALPHABET = "abcdefghijklmnopqrstuvwxyz";

	/**Constructeur d'un algorithme de Vigenère selon une clé donnée
	 * @param key Clé de chiffrement compris contennant des lettres allant de 
	 * a à z (minuscule) sous format de String
	 * @throws ServerError Lance une exception lorsque le paramètre n'est pas 
	 * un String contenant uniquement des lettres de a à z (minuscule)
	 */
	public Vigenere(String key) throws ServerError {
		Pattern pattern = Pattern.compile("^[a-z]+$");
		if(!pattern.matcher(key).matches()) throw new ServerError("Encryption key should contains lowercase letters from a to z");
		this.key = key;
	}

	/**Méthode de chiffrement d'un nom vers un code
	 * selon le code de Vigenère et une clé
	 */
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

	/**Méthode de déchiffrement d'un code vers un nom
	 * selon le code de Vigenère et une clé
	 */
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