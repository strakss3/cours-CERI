package exceptionpackage;

/**Toutes les exceptions qui concernent le serveur
 * <ul>
 * <li>Faire un GET sur une personne qui n'existe pas
 * <li>Faire un GET sur un code qui n'existe pas
 * </ul>
 */
public class ServerError extends Exception {
	private static final long serialVersionUID = 1L;
	
	/**Constructeur vide de {@link ServerError}
	 */
	public ServerError() {
	}

	/**Constructeur avec message d'erreur
	 * @param message Message d'erreur avec arborescence des erreurs
	 */
	public ServerError(String message) {
		super("ServerError -> " + message);
	}
}
