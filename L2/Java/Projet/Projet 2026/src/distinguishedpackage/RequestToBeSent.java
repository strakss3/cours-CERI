package distinguishedpackage;

import java.io.FileOutputStream;
import java.io.IOException;
import exceptionpackage.DataError;

/**Requête : stocke le texte d'une requête transmise d'un client à un destinataire.
 */
public class RequestToBeSent implements InterfaceForObjectMessage {
	private static final long serialVersionUID = 1L;
	
	/**Texte de la requête.
	 */
	private String object;
	/**Nom du client expéditeur.
	 */
	private String from;
	/**Nom du client destinataire.
	 */
	private String dest;
	
	/**Constructeur sans argument : le texte est vide (null), l'expéditeur et le destinataire sont vides.
	 */
	public RequestToBeSent() {
		this.object = null;
		this.from = "";
		this.dest = "";
	}

	/**Redéfinition de la méthode toString() de Object pour l'affichage de la requête.
	 */
	@Override
	public String toString() {
		return "RequestToBeSent [object=" + object + ", from=" + from + ", dest=" + dest + "]";
	}

	/**Affiche l'expéditeur et le destinataire de la requête puis son texte.
	 */
	@Override
	public void display() {
		System.out.println("Request from \"" + from + "\" to \"" + dest + "\"");
		System.out.println(object);
	}

	/**Renvoie le texte.
	 * @return Texte sous format de String.
	 */
	@Override
	public Object getObject() {
		return this.object;
	}

	/**Modifie le texte.
	 * @param object Texte sous format de String.
	 */
	@Override
	public void setObject(Object object) {
		this.object = (String)object;
	}

	@Override
	public String getFrom() {
		return this.from;
	}

	@Override
	public void setFrom(String from) {
		this.from = from;
	}

	@Override
	public String getDest() {
		return this.dest;
	}

	@Override
	public void setDest(String dest) {
		this.dest = dest;
	}
	
	/**Enregistre le texte dans un fichier au chemin donné.
	 * @param path Chemin du fichier à créer.
	 * @throws DataError Lance une exception lorsque l'écriture du fichier échoue.
	 */
	@Override
	public void downloadObject(String path) throws DataError {
		try(FileOutputStream file = new FileOutputStream(path)) {
			file.write(this.object.getBytes());
		}
		catch (IOException e) {
			throw new DataError("Something went wrong during downloading");
		}
	}
}
