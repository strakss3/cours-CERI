package exceptionpackage;

/**Toutes les exceptions qui concernent la connexion au serveur :
 * <ul>
 * <li>N'arrive pas a se connecter au serveur
 * <li>Nom de client existe déjà
 * <li>Entre la commande CONNECT alors qu'on est déjà connecté
 * <li>Entre des commande de communication avec
 * le serveur alors qu'il n'est pas connecté
 * </ul>
 */
public class LoginError extends ClientError {
	private static final long serialVersionUID = 1L;
	
	/**Constructeur vide de {@link LoginError}
	 */
	public LoginError() {
	}

	/**Constructeur avec message d'erreur
	 * @param message Message d'erreur avec arborescence des erreurs
	 */
	public LoginError(String message) {
		super("LoginError -> " + message);
	}
}
