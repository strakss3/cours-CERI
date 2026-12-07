package exceptionpackage;

/**Toutes les exceptions qui concernent le client
 */
public class ClientError extends Exception {
	private static final long serialVersionUID = 1L;
	
	/**Constructeur vide de {@link ClientError}
	 */
	public ClientError() {
	}

	
	/**Constructeur avec message d'erreur
	 * @param message Message d'erreur avec arborescence des erreurs
	 */
	public ClientError(String message) {
		super("ClientError -> " + message);
	}
}
