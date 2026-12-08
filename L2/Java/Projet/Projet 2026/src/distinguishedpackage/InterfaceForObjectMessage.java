package distinguishedpackage;

import java.io.Serializable;
import exceptionpackage.DataError;

/**Interface commune aux objets pouvant être contenus dans un {@link DistinguishedNameObject} (message, fichier, requête).
 * Elle est sérialisable afin de pouvoir être transmise entre le client et le serveur.
 */
public interface InterfaceForObjectMessage extends Serializable {
	/**Affiche le contenu de l'objet dans le terminal.
	 */
	public void display();
	/**Renvoie le contenu de l'objet.
	 * @return Contenu de l'objet, son type dépend de la classe qui implémente l'interface.
	 */
	public Object getObject();
	/**Modifie le contenu de l'objet.
	 * @param object Nouveau contenu de l'objet, son type dépend de la classe qui implémente l'interface.
	 */
	public void setObject(Object object);
	/**Renvoie le nom du client à l'origine de l'objet.
	 * @return Nom du client expéditeur.
	 */
	public String getFrom();
	/**Modifie le nom du client à l'origine de l'objet.
	 * @param from Nom du client expéditeur.
	 */
	public void setFrom(String from);
	/**Renvoie le nom du client destinataire de l'objet.
	 * @return Nom du client destinataire.
	 */
	public String getDest();
	/**Modifie le nom du client destinataire de l'objet.
	 * @param dest Nom du client destinataire.
	 */
	public void setDest(String dest);
	/**Enregistre le contenu de l'objet dans un fichier.
	 * @param path Chemin du fichier à créer.
	 * @throws DataError Lance une exception lorsque l'écriture du fichier échoue.
	 */
	public void downloadObject(String path) throws DataError;
}
