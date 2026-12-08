package distinguishedname;

import java.util.ArrayList;
import exceptionpackage.DataError;

/**ArrayList de DistinguishedNameObject stockant l'ensemble des messages et des fichiers créés par le client.
 */
public class DistinguishedNameObjectList extends ArrayList<DistinguishedNameObject> {
	private static final long serialVersionUID = 1L;
	
	/**Constructeur sans argument de la classe permettant de créer une liste vide de DistinguishedNameObject.
	 */
	public DistinguishedNameObjectList() {
	}

	/**Méthode qui génère la liste des DistinguishedName de tous les éléments, utilisée pour synchroniser la liste avec le serveur.
	 * @return Liste des DistinguishedName (nom et code) de tous les éléments.
	 */
	public DistinguishedNameList generateDnl() {
		DistinguishedNameList listDnl = new DistinguishedNameList();
		for(int i = 0 ; i < size() ; i++) {
			listDnl.add(get(i).dn);
		}
		return listDnl;
	}
	
	/**Méthode qui renvoie l'index du premier élément ayant le même code que celui passé en paramètre.
	 * Renvoie -1 si l'élément n'est pas présent.
	 * @param code Code de l'élément recherché.
	 * @return Index du premier élément ayant le même code que celui passé en paramètre ou -1 si l'élément n'est pas présent.
	 */
	public int indexFromCode(String code) {
		for(int i = 0 ; i < size() ; i++) {
			if(get(i).dn.code.equals(code)) return i;
		}
		return -1;
	}
	
	/**Méthode qui renvoie l'index du premier élément ayant le même nom que celui passé en paramètre.
	 * Renvoie -1 si l'élément n'est pas présent.
	 * @param name Nom de l'élément recherché.
	 * @return Index du premier élément ayant le même nom que celui passé en paramètre ou -1 si l'élément n'est pas présent.
	 */
	public int indexFromName(String name) {
		for(int i = 0 ; i < size() ; i++) {
			if(get(i).dn.name.equals(name)) return i;
		}
		return -1;
	}
	
	/**Méthode qui indique si un élément possède le code passé en paramètre.
	 * @param code Code de l'élément recherché.
	 * @return true si un élément possède ce code, false sinon.
	 */
	public boolean containsWithCode(String code) {
		return indexFromCode(code) != -1;
	}
	
	/**Méthode qui indique si un élément possède le nom passé en paramètre.
	 * @param code Nom de l'élément recherché.
	 * @return true si un élément possède ce nom, false sinon.
	 */
	public boolean containsWithName(String code) {
		return indexFromName(code) != -1;
	}
	
	/**Méthode qui supprime le premier élément ayant le même nom que celui passé en paramètre.
	 * @param name Nom de l'élément à supprimer.
	 * @throws DataError Lance une exception lorsqu'aucun élément ne porte ce nom.
	 */
	public void removeFromName(String name) throws DataError{
		for(int i = 0 ; i < size() ; i++) {
			if (get(i).dn.name.equals(name)) {
				remove(i);
				return;
			}
		}
		throw new DataError("No elements removed");
	}

	/**Méthode qui renvoie le premier élément ayant le même code que celui passé en paramètre.
	 * @param code Code de l'élément recherché.
	 * @return Élément ayant ce code ou null si l'élément n'est pas présent.
	 */
	public DistinguishedNameObject getFromCode(String code) {
		for(int i = 0 ; i < size() ; i++) {
			if(get(i).dn.code.equals(code)) {
				return get(i);
			}
		}
		return null;
	}
}