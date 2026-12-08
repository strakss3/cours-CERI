package distinguishedpackage;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.HashMap;
import encryptionpackage.*;
import exceptionpackage.DataError;
import exceptionpackage.ServerError;

/**Fabrique unique (singleton) de {@link DistinguishedNameObject}.
 * Elle crée les messages et les fichiers du client, chiffre leur nom via l'algorithme de chiffrement choisi
 * et les stocke dans la liste du client.
 */
public class DistinguishedNameObjectFactory {

	/**Nom du client, enregistré comme expéditeur des objets créés.
	 */
	private static String USER_NAME;
	/**Instance unique de la fabrique.
	 */
	private static DistinguishedNameObjectFactory DNOF;
	/**Algorithme de chiffrement utilisé pour obtenir le code d'un nom.
	 */
	private final Encryption method;
	/**Liste de tous les {@link DistinguishedNameObject} créés par le client.
	 */
	private DistinguishedNameObjectList dnol;
	/**Table associant le nom d'un algorithme de chiffrement ({@code "Cesar"} ou {@code "Vigenere"}) à sa méthode de fabrication.
	 */
	private final HashMap<String, EncryptionCreator> encryptionMap = new HashMap<String, EncryptionCreator>();

	/**Renvoie l'instance unique de la fabrique et la crée lors du premier appel.
	 * Les paramètres ne sont utilisés que lors de cette première création.
	 * @param userName Nom du client.
	 * @param encryptionMethod Nom de l'algorithme de chiffrement ({@code "Cesar"} ou {@code "Vigenere"}).
	 * @param encryptionKey Clé de l'algorithme de chiffrement sous format de String.
	 * @return L'instance unique de la fabrique.
	 * @throws ServerError Lance une exception lorsque la clé de chiffrement n'est pas dans le bon format.
	 */
	public static DistinguishedNameObjectFactory getInstance(String userName, String encryptionMethod, String encryptionKey) throws ServerError {
		if (DNOF == null) {
			DNOF = new DistinguishedNameObjectFactory(userName, encryptionMethod, encryptionKey);
		}
		return DNOF;
	}

	/**Constructeur de la fabrique : crée une liste vide et configure l'algorithme de chiffrement.
	 * @param userName Nom du client.
	 * @param encryptionMethod Nom de l'algorithme de chiffrement ({@code "Cesar"} ou {@code "Vigenere"}).
	 * @param encryptionKey Clé de l'algorithme de chiffrement sous format de String.
	 * @throws ServerError Lance une exception lorsque la clé de chiffrement n'est pas dans le bon format.
	 */
	private DistinguishedNameObjectFactory(String userName, String encryptionMethod, String encryptionKey) throws ServerError {
		this.dnol = new DistinguishedNameObjectList();
		USER_NAME = userName;
		encryptionMap.put("Cesar", key -> new Cesar(key));
		encryptionMap.put("Vigenere", key -> new Vigenere(key));
		EncryptionCreator creator = encryptionMap.get(encryptionMethod);
		if(creator == null) {
			throw new ServerError("This encryption algorith do not exist");
		}
		method = creator.create(encryptionKey);

	}

	/**Redéfinition de la méthode clone() de Object : renvoie l'instance existante au lieu d'en créer une nouvelle.
	 * @return L'instance unique de la fabrique.
	 * @throws CloneNotSupportedException N'est jamais lancée, présente uniquement dans la signature de la méthode redéfinie.
	 */
	@Override
	protected Object clone() throws CloneNotSupportedException {
		return DistinguishedNameObjectFactory.DNOF;
	}

	/**Crée un objet contenant un message, chiffre son nom et l'ajoute à la liste.
	 * @param name Nom en clair du message.
	 * @param argument Texte du message.
	 */
	public void createDnoFromAdd(String name, String argument) {
		String code = method.getCodeFromName(name);
		StringToBeSent object = new StringToBeSent();
		object.setObject(argument);
		object.setFrom(USER_NAME);
		DistinguishedNameObject newDno = new DistinguishedNameObject(object, name, code);
		this.dnol.add(newDno);
	}

	/**Crée un objet contenant un fichier, chiffre son nom et l'ajoute à la liste.
	 * @param name Nom en clair du fichier.
	 * @param argument Chemin du fichier à lire.
	 * @throws DataError Lance une exception lorsque le fichier est introuvable ou ne peut pas être lu.
	 */
	public void createDnoFromFile(String name, String argument) throws DataError {
		try {
			FileToBeSent object = new FileToBeSent();
			object.setObject(Files.readAllBytes(Paths.get(argument)));
			object.setFrom(USER_NAME);
			String code = method.getCodeFromName(name);
			DistinguishedNameObject newDno= new DistinguishedNameObject(object, name, code);
			this.dnol.add(newDno);

		} catch (Exception e) {
			throw new DataError("No such file exist");
		}
	}

	/**Renvoie l'objet de la liste ayant le code passé en paramètre.
	 * @param code Code de l'objet recherché.
	 * @return Objet ayant ce code ou null s'il n'est pas présent.
	 */
	public DistinguishedNameObject getDnoFromCode(String code) {
		return dnol.getFromCode(code);
	}

	/**Indique si un objet de la liste possède le code passé en paramètre.
	 * @param code Code de l'objet recherché.
	 * @return true si un objet possède ce code, false sinon.
	 */
	public boolean dnolContainsWithCode(String code) {
		return dnol.containsWithCode(code);
	}

	/**Indique si un objet de la liste possède le nom passé en paramètre.
	 * @param code Nom de l'objet recherché.
	 * @return true si un objet possède ce nom, false sinon.
	 */
	public boolean dnolContainsWithName(String code) {
		return dnol.containsWithName(code);
	}

	/**Supprime de la liste l'objet ayant le nom passé en paramètre.
	 * @param name Nom de l'objet à supprimer.
	 * @throws DataError Lance une exception lorsqu'aucun objet ne porte ce nom.
	 */
	public void removeDnoFromName(String name) throws DataError {
		dnol.removeFromName(name);
	}

	/**Redéfinition de la méthode toString() de Object pour l'affichage de la liste des objets.
	 */
	@Override
	public String toString() {
		return "[dnol=" + dnol + "]";
	}

	/**Génère la liste des DistinguishedName de tous les objets, utilisée pour synchroniser la liste avec le serveur.
	 * @return Liste des DistinguishedName (nom et code) de tous les objets.
	 */
	public DistinguishedNameList generateDnl() {
		return dnol.generateDnl();
	}

	/**Affiche dans le terminal tous les objets de la liste.
	 */
	public void displayDnol() {
		for (DistinguishedNameObject dno : dnol) {
			System.out.println(dno);
		}
	}
}
