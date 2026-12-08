package distinguishedpackage;

import java.io.FileOutputStream;
import java.io.IOException;
import exceptionpackage.DataError;

/**Contenu de type fichier : stocke les octets d'un fichier afin de pouvoir le transmettre à un autre client.
 */
public class FileToBeSent implements InterfaceForObjectMessage {
	private static final long serialVersionUID = 1L;
	
	/**Octets du fichier.
	 */
	private byte[] object;
	/**Nom du client à l'origine du fichier.
	 */
	private String from;
	/**Nom du client destinataire du fichier.
	 */
	private String dest;

	/**Constructeur sans argument : le contenu est vide (null), l'expéditeur et le destinataire sont vides.
	 */
	public FileToBeSent() {
		this.object = null;
		this.from = "";
		this.dest = "";
	}

	/**Redéfinition de la méthode toString() de Object pour l'affichage via la commande DISPLAY.
	 * Le contenu du fichier est converti en texte.
	 */
	@Override
	public String toString() {
		return "File: \"" + new String(object) + "\", From: " + from + ", Dest: " + dest;
	}

	/**Affiche le contenu du fichier converti en texte.
	 */
	@Override
	public void display() {
		System.out.println(new String(object));
	}

	/**Renvoie le contenu du fichier.
	 * @return Octets du fichier (tableau de byte).
	 */
	@Override
	public Object getObject() {
		return this.object;
	}

	/**Modifie le contenu du fichier.
	 * @param object Octets du fichier (tableau de byte).
	 */
	@Override
	public void setObject(Object object) {
		this.object = (byte[])object;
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

	/**Enregistre les octets du fichier dans un fichier au chemin donné.
	 * @param path Chemin du fichier à créer.
	 * @throws DataError Lance une exception lorsque l'écriture du fichier échoue.
	 */
	@Override
	public void downloadObject(String path) throws DataError {
		try(FileOutputStream file = new FileOutputStream(path)) {
			file.write(this.object);
		}
		catch (IOException e) {
			throw new DataError("Something went wrong during downloading");
		}
	}
	
	
}
