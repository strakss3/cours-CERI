package distinguishedname;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;


/**ArrayList de DistinguishedName permettant de syncroniser sa liste de nom de fichiers ou de message au serveur
 */
public class DistinguishedNameList extends ArrayList<DistinguishedName> implements Serializable {
	private static final long serialVersionUID = 1L;
	
	/**Constructeur sans argument de la classe permettant de créer une liste vide de DistinguishedName.
	 */
	public DistinguishedNameList() {
	}

	
	/**Méthode qui renvoie l'index du première élément ayant le même code que celui passé en paramètre.
	 * Renvoie -1 si l'élément n'est pas présent.
	 * @param code Code du DistinguishedName recherché
	 * @return Index du première élément ayant le même code que celui passé en paramètre ou -1 si l'élément n'est pas présent.
	 */
	public int indexFromCode(String code) {
		for(int i = 0 ; i < size() ; i++) {
			if(get(i).code.equals(code)) return i;
		}
		return -1;
	}
	
	/**Méthode qui renvoie l'index du première élément ayant le même nom que celui passé en paramètre.
	 * Renvoie -1 si l'élément n'est pas présent.
	 * @param name Nom du DistinguishedName recherché
	 * @return Index du première élément ayant le même nom que celui passé en paramètre ou -1 si l'élément n'est pas présent.
	 */
	public int indexFromName(String name) {
		for(int i = 0 ; i < size() ; i++) {
			if(get(i).name.equals(name)) return i;
		}
		return -1;
	}
}