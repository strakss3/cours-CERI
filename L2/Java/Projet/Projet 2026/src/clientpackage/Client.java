package clientpackage;

import java.util.HashMap;
import java.util.Scanner;
import java.util.regex.Pattern;
import distinguishedname.*;
import exceptionpackage.*;

/**Interface fonctionnelle représentant une commande du client saisie dans le terminal.
 */
@FunctionalInterface
interface Command {
	/**Exécute la commande.
	 * @param scan Scanner de lecture des saisies de l'utilisateur
	 * @throws ClientError Lance une exception lorsque la commande échoue côté client
	 * @throws ServerError Lance une exception lorsque la commande échoue côté serveur
	 */
	void run(Scanner scan) throws ClientError, ServerError;
}

/**Programme client en ligne de commande permettant de gérer sa liste de messages et de fichiers chiffrés.
 * Chaque commande est associée à une méthode, la liste des commandes est affichée par HELP.
 */
public class Client {

	/**Nom du client connecté au serveur.
	 */
	public static String CLIENT_NAME;
	/**Instance unique de la fabrique de {@link DistinguishedNameObject} utilisée par le client.
	 * Vaut null tant que la commande CONNECT n'a pas été exécutée.
	 */
	public static DistinguishedNameObjectFactory DNOF;
	/**Indique si la lecture des commandes est en cours. Passe à false avec la commande QUIT.
	 */
	public static boolean RUNNING;

	/**Point d'entrée du programme : affiche la bannière puis lit et exécute les commandes saisies jusqu'à la commande QUIT.
	 * Les erreurs sont affichées sur la sortie d'erreur sans arrêter le programme.
	 * @param args Arguments de la ligne de commande (non utilisés)
	 */
	public static void main(String[] args) {

		HashMap<String, Command> mapCommand = new HashMap<String, Command>();
		mapCommand.put("HELP", scan -> Client.helpCommand());
		mapCommand.put("CONNECT", scan -> Client.connectCommand(scan));
		mapCommand.put("ADD", scan -> Client.addCommand(scan));
		mapCommand.put("FILE", scan -> Client.fileCommand(scan));
		mapCommand.put("DEL", scan -> Client.delCommand(scan));
		mapCommand.put("LIST", scan -> Client.listCommand());
		mapCommand.put("DISPLAY", scan -> Client.displayCommand());
		mapCommand.put("GET", scan -> Client.getCommand(scan));
		mapCommand.put("PRIVATE", scan -> Client.privateCommand(scan));
		mapCommand.put("QUIT", scan -> Client.quitCommand());

		System.out.println("########################");
		System.out.println("#        CLIENT        #");
		System.out.println("########################");
		System.out.println();

		Scanner scan = new Scanner(System.in);
		String command;
		RUNNING = true;
		while(RUNNING) {
			try {
				System.out.print(">");
				command = scan.nextLine().trim().toUpperCase();
				if(command.isEmpty()) continue;
				Command action = mapCommand.get(command);
				if(action != null) action.run(scan);
				else throw new SyntaxError("This command do not exist, try HELP");
			}
			catch(Exception e) {
				System.err.println(e.getMessage());
			}
			System.out.println();
		}
		scan.close();
		System.out.println("Connection closed...");
		System.out.println("Program stoped");
	}

	/**Commande HELP : affiche la liste de toutes les commandes disponibles.
	 */
	public static void helpCommand() {
		System.out.println("HELP: display all commands");
		System.out.println("CONNECT: connect to the server");
		System.out.println("ADD: add String message to your list");
		System.out.println("FILE: add file to your list");
		System.out.println("DEL: remove an element from your list");
		System.out.println("LIST: synchronize local list with server's one");
		System.out.println("DISPLAY: display list content");
		System.out.println("GET: get an oblject from another client");
		System.out.println("PRIVATE: send a private message to another client");
		System.out.println("QUIT: close the connection with server");
	}

	/**Commande CONNECT : demande le nom du client puis crée la fabrique de {@link DistinguishedNameObject}
	 * (chiffrement de César avec la clé 1).
	 * @param scan Scanner de lecture des saisies de l'utilisateur
	 * @throws ServerError Lance une exception lorsque la clé de chiffrement n'est pas dans le bon format
	 */
	public static void connectCommand(Scanner scan) throws ServerError {
		System.out.println("Connexion in progress ...");
		System.out.println("Name:");
		String clientName = scan.nextLine();
		DNOF = DistinguishedNameObjectFactory.getInstance(clientName, "Cesar", "1");
	}

	/**Commande ADD : demande un nom puis un texte et ajoute le message à la liste du client.
	 * Le nom ne doit contenir que des lettres minuscules et ne pas être déjà utilisé.
	 * @param scan Scanner de lecture des saisies de l'utilisateur
	 * @throws SyntaxError Lance une exception lorsque le nom ne contient pas uniquement des lettres minuscules
	 * @throws DataError Lance une exception lorsqu'un élément porte déjà ce nom
	 */
	public static void addCommand(Scanner scan) throws SyntaxError, DataError {
		System.out.println("Name:");
		String objectName = scan.nextLine();
		Pattern pattern = Pattern.compile("^[a-z]+$");
		if(!pattern.matcher(objectName).find()) throw new SyntaxError("Text name should only contains lowercase letters");
		if(DNOF.dnolContainsWithName(objectName)) throw new DataError("An element is already named \"" + objectName + "\". Delete it first with DEL");
		System.out.println("Text:");
		String objectContent = scan.nextLine();
		DNOF.createDnoFromAdd(objectName, objectContent);
	}

	/**Commande FILE : demande un nom puis un chemin et ajoute le fichier à la liste du client.
	 * Le nom ne doit contenir que des lettres minuscules et ne pas être déjà utilisé.
	 * @param scan Scanner de lecture des saisies de l'utilisateur
	 * @throws SyntaxError Lance une exception lorsque le nom ne contient pas uniquement des lettres minuscules
	 * @throws DataError Lance une exception lorsqu'un élément porte déjà ce nom ou que le fichier est introuvable
	 */
	public static void fileCommand(Scanner scan) throws SyntaxError, DataError {
		System.out.println("Name:");
		String objectName = scan.nextLine();
		Pattern pattern = Pattern.compile("^[a-z]+$");
		if(!pattern.matcher(objectName).find()) throw new SyntaxError("Text name should only contains lowercase letters");
		if(DNOF.dnolContainsWithName(objectName)) throw new DataError("An element is already named \"" + objectName + "\". Delete it first with DEL");
		System.out.println("Path:");
		String objectContent = scan.nextLine();
		DNOF.createDnoFromFile(objectName, objectContent);
	}

	/**Commande DEL : demande un nom et supprime l'élément correspondant de la liste du client.
	 * @param scan Scanner de lecture des saisies de l'utilisateur
	 * @throws SyntaxError Lance une exception lorsque le nom ne contient pas uniquement des lettres minuscules
	 * @throws DataError Lance une exception lorsqu'aucun élément ne porte ce nom
	 */
	public static void delCommand(Scanner scan) throws SyntaxError, DataError {
		System.out.println("Name:");
		String objectName = scan.nextLine();
		Pattern pattern = Pattern.compile("^[a-z]+$");
		if(!pattern.matcher(objectName).find()) throw new SyntaxError("Text name should only contains lowercase letters");
		DNOF.removeDnoFromName(objectName);
		System.out.println(objectName + " successfully deleted");
	}

	/**Commande LIST : génère la liste des {@link DistinguishedName} du client afin de la synchroniser avec celle du serveur.
	 */
	public static void listCommand() {
		DistinguishedNameList dnl = DNOF.generateDnl();
		//Antoine
	}

	/**Commande DISPLAY : affiche le contenu de la liste du client.
	 */
	public static void displayCommand() {
		DNOF.displayDnol();
	}

	/**Commande GET : demande un code et le client d'origine, récupère l'objet correspondant
	 * puis propose de l'afficher (V) ou de le télécharger dans un fichier (D).
	 * @param scan Scanner de lecture des saisies de l'utilisateur
	 * @throws DataError Lance une exception lorsque le téléchargement du fichier échoue
	 */
	public static void getCommand(Scanner scan) throws DataError {
		System.out.println("Code:");
		String code = scan.nextLine();
		System.out.println("From:");
		String from = scan.nextLine();
		//Antoine

		DistinguishedNameObject dno = DNOF.getDnoFromCode(code);
		System.out.println();
		System.out.println("File received...");
		System.out.println("Would you like to (D)ownload or (V)iew the file ? ");
		String input = scan.nextLine();
		switch (input.toLowerCase()) {
		case "v":
			System.out.println();
			dno.getObject().display();
			break;

		case "d":
			System.out.println("File name:");
			input = scan.nextLine();
			dno.downloadObject(input);
			System.out.println("File successfully downloaded...");
			break;

		default:
			System.out.println("Input not supported...");
			break;
		}
	}

	/**Commande PRIVATE : envoie un message privé à un autre client.
	 * @param scan Scanner de lecture des saisies de l'utilisateur
	 */
	public static void privateCommand(Scanner scan) {
		//Antoine
	}

	/**Commande QUIT : arrête la lecture des commandes et ferme la connexion avec le serveur.
	 */
	public static void quitCommand() {
		RUNNING = false;
		System.out.println("Closing connection with server...");
	}
}
