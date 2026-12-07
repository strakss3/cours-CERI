package distinguishedname;

import java.io.Serializable;

/** Classe stoquant le nom en clair d'un fichier ou d'un message ainsi que ce nom chiffré.
 */
public class DistinguishedName implements Serializable {
	private static final long serialVersionUID = 1L;

	/**Nom en clair du fichier ou message.
	 */
	public String name;
	/**Nom du fichier ou message chiffré selon une algorithme de chiffrement et d'une clé.
	 */
	public String code;
	
	
	/**Constructeur d'un object de type DistinguishedName.
	 * @param name Nom en clair.
	 * @param code Nom déjà chiffré via un algorithme de chiffrement.
	 */
	public DistinguishedName(String name, String code) {
		this.name = name;
		this.code = code;
	}

	
	
	public String getName() {
		return name;
	}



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
