package exceptionpackage;

/**Toutes les exceptions qui concernent les entrées du client :
 * <ul>
 * <li>Entrée de commande inconnue
 * <li>Chemin de fichier introuvable
 * <li>Mauvaise syntaxe de nom pour le chiffrement
 * <li>Utilisation d'un algorithme qui n'existe pas
 * </ul>
 */
public class SyntaxError extends ClientError {
	private static final long serialVersionUID = 1L;
	
	/**Constructeur vide de {@link SyntaxError}
	 */
	public SyntaxError() {
	}

	/**Constructeur avec message d'erreur
	 * @param message Message d'erreur avec arborescence des erreurs
	 */
	public SyntaxError(String message) {
		super("SyntaxError -> " + message);
	}
}
