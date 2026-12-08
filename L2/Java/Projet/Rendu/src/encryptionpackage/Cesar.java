package encryptionpackage;

import java.util.regex.Pattern;
import exceptionpackage.ServerError;

/**Algorithme de chiffrement de César : chaque lettre du nom est décalée dans
 * l'alphabet d'un nombre fixe de positions en fonction de la clé.
 * Seule les lettres de A à Z sont pris en charge.
 */
public class Cesar implements Encryption {

	/**Clé de chiffrement compris entre 1 et 25
	 */
	private final int key;
	/**Alphabet pour appliquer le décalage
	 */
	private static final String ALPHABET = "abcdefghijklmnopqrstuvwxyz";

	/**Constructeur d'un algorithme de César selon une clé donnée
	 * @param key Clé de chiffrement compris entre 1 et 25 sous format de String
	 * @throws ServerError Lance une exception lorsque le paramètre n'est pas un String d'un chiffre compris entre 1 et 25
	 */
	public Cesar(String key) throws ServerError {
		Pattern pattern = Pattern.compile("^([1-9]|1[0-9]|2[0-5])$");
		if(!pattern.matcher(key).matches()) throw new ServerError("Encryption key should be a number between 1 and 25");
		this.key = Integer.parseInt(key);
	}

	/**Méthode de chiffrement d'un nom vers un 
	 * code selon le code de César et une clé
	 */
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

	/**Méthode de déchiffrement d'un code vers un nom
	 * selon le code de César et une clé
	 */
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
