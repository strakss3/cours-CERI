package encryptionpackage;

import exceptionpackage.ServerError;

/**Interface fonctionnelle décrivant la fabrication 
 * d'un algorithme de chiffrement à partir d'une clé.
 */
@FunctionalInterface
public interface EncryptionCreator {
	/**Fabrique un algorithme de chiffrement configuré avec la clé donnée.
	 * @param key Clé de l'algorithme, sous forme de String
	 * @return L'algorithme de chiffrement correspondant
	 * @throws ServerError Lance une exception lorsque la clé de chiffrement n'est pas dans le bon format
	 */
	public Encryption create(String key) throws ServerError;
}
