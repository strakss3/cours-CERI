package encryptionpackage;

/**Contrat commun à tous les algorithmes de chiffrement des noms d'objets.
 */
public interface Encryption {
	/**Méthode de chiffrement d'un nom vers un code
	 * @param name Nom à chiffrer composé uniquement de lettres de A à Z
	 * @return Code correspondant au nom chiffré
	 */
	public String getCodeFromName(String name);
	/**Méthode de déchiffrement d'un code vers un nom
	 * @param code Code à déchiffrer composé uniquement de lettres de A à Z
	 * @return Nom correspondant au code déchiffré
	 */
	public String getNameFromCode(String code);
}
