package distinguishedname;

import java.io.Serializable;

import exceptionpackage.DataError;

/**Class stoquant les informations d'un message ou d'un fichier transimit via la commande GET.
 */
public class DistinguishedNameObject implements Serializable {
	private static final long serialVersionUID = 1L;
	
	/**Attribut stoquant le nom et le code du fichier / message.
	 */
	public DistinguishedName dn;
	/**Instance d'une classe implémentant l'interface {@link InterfaceForObjectMessage} qui va stoquer les données de la transmission.
	 */
	public InterfaceForObjectMessage object;

	/**Constructeur de la classe
	 * @param object Instance d'une class implémentant l'interface {@link InterfaceForObjectMessage}.
	 * @param name Nom du fichier / message.
	 * @param code Nom du fichier / message chiffré via un algorithme de chiffrement.
	 */
	public DistinguishedNameObject(Object object, String name, String code) {
		this.dn = new DistinguishedName(name, code);
		this.object = (InterfaceForObjectMessage)object;
	}
	
	public DistinguishedName getDn() {
		return this.dn;
	}

	public InterfaceForObjectMessage getObject() {
		return this.object;
	}

	/**Redéfinition de la méthode toString() de Object pour l'affichage des DistinguishedNameObject via la commande DISPLAY.
	 */
	@Override
	public String toString() {
		return "[" + dn + ", " + object + "]";
	}
	
	public void downloadObject(String path) throws DataError {
		this.object.downloadObject(path);
	}
}
