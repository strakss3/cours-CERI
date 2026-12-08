package distinguishedpackage;

import java.io.Serializable;

/** Classe stoquant le nom en clair d'un fichier ou d'un message ainsi que ce nom chiffré.
 */
public class DistinguishedName implements Serializable {
	private static final long serialVersionUID = 1L;

	/**Nom en clair du fichier ou message.
	 */
	private String name;
	/**Nom du fichier ou message chiffré selon une algorithme de chiffrement et d'une clé.
	 */
	private String code;
	
	
	/**Constructeur d'un object de type DistinguishedName.
	 * @param name Nom en clair.
	 * @param code Nom déjà chiffré via un algorithme de chiffrement.
	 */
	DistinguishedName(String name, String code) {
		this.name = name;
		this.code = code;
	}
	
	/**Getteur du nom de l'objet
	 * @return Nom de l'objet
	 */
	public String getName() {
		return name;
	}
	
	/**Getteur du code de l'objet
	 * @return Code de l'objet
	 */
	public String getCode() {
		return code;
	}

	/**Setteur du nom de l'objet
	 * @param name Nom de l'objet
	 */
	public void setName(String name) {
		this.name = name;
	}

	/**Redéfinition de la méthode toString() de Object pour l'affichage des DistinguishedNameObject via la commande DISPLAY.
	 */
	@Override
	public String toString() {
		return "Name: " + name + ", Code: " + code;
	}
}
