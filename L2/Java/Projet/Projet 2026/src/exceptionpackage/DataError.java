package exceptionpackage;

/**Toutes les exceptions qui concernent les datas manipulées par le client :
 * <ul>
 * <li>Creation d'objet avec un nom déjà existant
 * <li>Ajouter un fichier qui n'existe pas
 * <li>Supprimer un objet que l'on a pas créé
 * <li>Cloner un DNOF
 * </ul>
 */
public class DataError extends ClientError {
	private static final long serialVersionUID = 1L;
	
	/**Constructeur vide de {@link DataError}
	 */
	public DataError() {
	}

	/**Constructeur avec message d'erreur
	 * @param message Message d'erreur avec arborescence des erreurs
	 */
	public DataError(String message) {
		super("DataError -> " +message);
	}
}
