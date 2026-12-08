package distinguishedpackage;

import java.io.Serializable;
import exceptionpackage.DataError;

/**Class stoquant les informations d'un message ou d'un fichier transimit via la commande GET.
 */
public class DistinguishedNameObject implements Serializable {
	private static final long serialVersionUID = 1L;
	
	/**Attribut stoquant le nom et le code du fichier / message.
	 */
	private DistinguishedName dn;
	/**Instance d'une classe implémentant l'interface {@link InterfaceForObjectMessage} qui va stoquer les données de la transmission.
	 */
	private InterfaceForObjectMessage object;

	/**Constructeur de la classe
	 * @param object Instance d'une class implémentant l'interface {@link InterfaceForObjectMessage}.
	 * @param name Nom du fichier / message.
	 * @param code Nom du fichier / message chiffré via un algorithme de chiffrement.
	 */
	public DistinguishedNameObject(Object object, String name, String code) {
		this.dn = new DistinguishedName(name, code);
		this.object = (InterfaceForObjectMessage)object;
	}
	
	/**Renvoie le nom et le code de l'objet.
	 * @return {@link DistinguishedName} de l'objet.
	 */
	public DistinguishedName getDn() {
		return this.dn;
	}

	/**Renvoie l'instance qui stocke les données de l'objet.
	 * @return Instance d'une classe implémentant l'interface {@link InterfaceForObjectMessage}.
	 */
	public InterfaceForObjectMessage getObject() {
		return this.object;
	}

	/**Redéfinition de la méthode toString() de Object pour l'affichage des DistinguishedNameObject via la commande DISPLAY.
	 */
	@Override
	public String toString() {
		return "[" + dn + ", " + object + "]";
	}
	
	/**Enregistre dans un fichier les données contenues dans l'objet.
	 * @param path Chemin du fichier à créer.
	 * @throws DataError Lance une exception lorsque l'écriture du fichier échoue.
	 */
	public void downloadObject(String path) throws DataError {
		this.object.downloadObject(path);
	}
}
